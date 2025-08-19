package com.tt.miniapp.permission.ui;

import X.C0XNL;
import X.C478750IjG;
import X.C487320Ix5;
import android.app.Activity;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.auth.constant.AuthEvent;
import com.bytedance.bdp.appbase.auth.ui.entity.AppAuthResultListener;
import com.bytedance.bdp.appbase.auth.ui.entity.AuthViewEventListener;
import com.bytedance.bdp.appbase.auth.ui.entity.AuthViewProperty;
import com.bytedance.bdp.appbase.auth.ui.entity.PermissionInfoEntity;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICnCall;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.bdp.appbase.util.ResUtils;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.JsonUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.tt.miniapp.base.ui.FilterDuplicateClickListener;
import com.tt.miniapp.lynx.BdpBulletService;
import com.tt.miniapp.lynx.StartUpParam;
import com.tt.miniapp.lynx.model.ContainerType;
import com.tt.miniapp.permission.PhoneNumberAuthHelper;
import com.tt.miniapp.permission.jointauth.JointAuthorizeService;
import com.tt.miniapp.permission.ui.phone.PhoneNumberRequester;
import com.tt.miniapp.permission.ui.view.PhoneNumberItem;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS611S0200000_35;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.json.JSONArray;

/* loaded from: classes30.dex */
public final class PhoneNumberAuthViewV2 extends BaseNativeAuthView implements ByteXGenericLifecycleObserver {
    public static final Companion Companion = new Companion();
    public View contentView;
    public boolean isFirstResume;
    public final ArrayList<PhoneNumberItem> phoneNumberItemList;
    public PhoneNumberItem selectedPhoneItem;

    public static final class Companion {
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            onPageResume(lifecycleOwner);
        }
    }

    private final void initView() {
        String str;
        BdpLogger.i("PhoneNumberAuthViewV2", "initView");
        if (!this.property.permissionInfo.isEmpty()) {
            SandboxJsonObject sandboxJsonObject = this.property.permissionInfo.get(0).extraData;
            if (sandboxJsonObject != null) {
                Object obj = sandboxJsonObject.get("phoneNumber");
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type org.json.JSONArray");
                renderPhoneNumberListView((JSONArray) obj);
                Object obj2 = sandboxJsonObject.get("purpose");
                View view = null;
                if ((obj2 instanceof String) && (str = (String) obj2) != null) {
                    View view2 = this.contentView;
                    if (view2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("contentView");
                    } else {
                        view = view2;
                    }
                    ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bsa)).setText(str);
                    return;
                }
                return;
            }
            return;
        }
        throw new IllegalArgumentException("permission info is null");
    }

    @Override // com.tt.miniapp.permission.ui.BaseNativeAuthView
    public void onAllowButtonClick() {
        ((JointAuthorizeService) this.appContext.getService(JointAuthorizeService.class)).authorizeJointAuth(true);
        PermissionInfoEntity permissionInfoEntity = this.property.permissionInfo.get(0);
        AppAuthResultListener mResultListener = getMResultListener();
        if (mResultListener != null) {
            List<AppAuthResultListener.PermissionEntity> listListOf = CollectionsKt__CollectionsJVMKt.listOf(new AppAuthResultListener.PermissionEntity(permissionInfoEntity.permissionKey, true));
            SandboxJsonObject sandboxJsonObject = new SandboxJsonObject();
            PhoneNumberItem phoneNumberItem = this.selectedPhoneItem;
            if (phoneNumberItem == null) {
                Intrinsics.throwUninitializedPropertyAccessException("selectedPhoneItem");
                phoneNumberItem = null;
            }
            sandboxJsonObject.put("id", Long.valueOf(phoneNumberItem.getId()));
            mResultListener.onGranted(listListOf, sandboxJsonObject);
        }
    }

    @Override // com.tt.miniapp.permission.ui.BaseNativeAuthView
    public View renderContentView(LayoutInflater layoutInflater) {
        Intrinsics.checkNotNullParameter(layoutInflater, "layoutInflater");
        View it = layoutInflater.inflate(R.layout.__res_0x7f0d0574, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(it, "it");
        this.contentView = it;
        it.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.tt.miniapp.permission.ui.PhoneNumberAuthViewV2$renderContentView$1$1
            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                PhoneNumberAuthViewV2 phoneNumberAuthViewV2 = this.this$0;
                phoneNumberAuthViewV2.appContext.addLifeObserver(phoneNumberAuthViewV2);
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                PhoneNumberAuthViewV2 phoneNumberAuthViewV2 = this.this$0;
                phoneNumberAuthViewV2.appContext.removeLifeObserver(phoneNumberAuthViewV2);
            }
        });
        initView();
        return it;
    }

    public final void createDivider(ViewGroup viewGroup) {
        View view = new View(this.activity);
        view.setBackgroundColor(ResUtils.getColor(R.color.__res_0x7f060442));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, (float) 0.5d, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        layoutParams.setMarginStart(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        viewGroup.addView(view, layoutParams);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onPageResume(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        if (this.isFirstResume) {
            BdpLogger.d("PhoneNumberAuthViewV2", "isFirstResume");
            this.isFirstResume = false;
            return;
        }
        Chain<NetResult<C478750IjG>> chainRequestPhoneNumberList = new PhoneNumberRequester(this.appContext).requestPhoneNumberList(new C487320Ix5());
        chainRequestPhoneNumberList.runOnMain();
        Chain<N> map = chainRequestPhoneNumberList.map(new ALambdaS948S0100000_11(this, 606));
        final AnonymousClass2 anonymousClass2 = (AnonymousClass2) new Function2<Flow, Throwable, Unit>() { // from class: com.tt.miniapp.permission.ui.PhoneNumberAuthViewV2.onPageResume.2
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Flow flow, Throwable th) {
                Throwable throwable = th;
                Intrinsics.checkNotNullParameter(flow, "$this$catch");
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("refresh phone number error: ");
                sb.append(throwable);
                BdpLogger.e("PhoneNumberAuthViewV2", StringBuilderCache.release(sb));
                return Unit.INSTANCE;
            }
        };
        map.catchJava(Throwable.class, new ICnCall() { // from class: com.tt.miniapp.permission.ui.PhoneNumberAuthViewV2$onPageResume$$inlined$catch$1
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final R call(Throwable param, Flow flow) {
                Function2 function2 = anonymousClass2;
                Intrinsics.checkNotNullExpressionValue(flow, "flow");
                Intrinsics.checkNotNullExpressionValue(param, "param");
                return (R) function2.invoke(flow, param);
            }
        }).start();
    }

    public final void renderPhoneNumberListView(final JSONArray jSONArray) {
        this.phoneNumberItemList.clear();
        View view = this.contentView;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentView");
            view = null;
        }
        LinearLayout linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bsd);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(linearLayout);
        JsonUtils.Companion.forEachJSONObject(jSONArray, new ALambdaS611S0200000_35(this, linearLayout, 30));
        PhoneNumberItem phoneNumberItem = this.phoneNumberItemList.get(0);
        phoneNumberItem.changeSelectedStatus(true);
        this.selectedPhoneItem = phoneNumberItem;
        getMCustomTextButton().setVisibility(0);
        if (jSONArray.length() < 2) {
            getMCustomTextButton().setText(this.activity.getString(R.string.__res_0x7f110c64));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getMCustomTextButton(), new FilterDuplicateClickListener() { // from class: com.tt.miniapp.permission.ui.PhoneNumberAuthViewV2.renderPhoneNumberListView.3
                @Override // com.tt.miniapp.base.ui.FilterDuplicateClickListener
                public void handleClick(View v) {
                    Intrinsics.checkNotNullParameter(v, "v");
                    AuthViewEventListener mEventListener = PhoneNumberAuthViewV2.this.getMEventListener();
                    if (mEventListener != null) {
                        AuthViewEventListener.DefaultImpls.onAuthEvent$default(mEventListener, AuthEvent.EVENT_OPEN_PHONE_NUMBER_MANAGE_PAGE, null, 2, null);
                    }
                    ((BdpBulletService) BdpManager.getInst().getService(BdpBulletService.class)).openMiniAppDynamicContainer(PhoneNumberAuthViewV2.this.appContext, new StartUpParam("phone_number_dialog", ContainerType.LYNX_PAGE.getValue(), "", PhoneNumberAuthHelper.INSTANCE.buildAddPhonePageSchema(PhoneNumberAuthViewV2.this.appContext, false), "", "", false), null);
                }
            });
        } else {
            getMCustomTextButton().setText(this.activity.getString(R.string.__res_0x7f110c65));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getMCustomTextButton(), new FilterDuplicateClickListener() { // from class: com.tt.miniapp.permission.ui.PhoneNumberAuthViewV2.renderPhoneNumberListView.4
                @Override // com.tt.miniapp.base.ui.FilterDuplicateClickListener
                public void handleClick(View v) {
                    Intrinsics.checkNotNullParameter(v, "v");
                    AuthViewEventListener mEventListener = PhoneNumberAuthViewV2.this.getMEventListener();
                    if (mEventListener != null) {
                        AuthViewEventListener.DefaultImpls.onAuthEvent$default(mEventListener, AuthEvent.EVENT_OPEN_PHONE_NUMBER_MANAGE_PAGE, null, 2, null);
                    }
                    ((BdpBulletService) BdpManager.getInst().getService(BdpBulletService.class)).openMiniAppDynamicContainer(PhoneNumberAuthViewV2.this.appContext, new StartUpParam("phone_number_dialog", ContainerType.LYNX_PAGE.getValue(), "", PhoneNumberAuthHelper.INSTANCE.buildManagePhonePageSchema(PhoneNumberAuthViewV2.this.appContext, jSONArray), "", "", false), null);
                }
            });
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PhoneNumberAuthViewV2(BdpAppContext appContext, Activity activity, AuthViewProperty property) {
        super(appContext, activity, property);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(property, "property");
        setShouldRestrictContainerHeight(false);
        this.isFirstResume = true;
        this.phoneNumberItemList = new ArrayList<>(3);
    }

    public final PhoneNumberItem createPhoneNumberItem(ViewGroup viewGroup, String str, long j) {
        final PhoneNumberItem phoneNumberItem = new PhoneNumberItem(this.activity, str, j);
        this.phoneNumberItemList.add(phoneNumberItem);
        View contentView = phoneNumberItem.getContentView();
        viewGroup.addView(contentView, new ViewGroup.LayoutParams(-1, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 52, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(contentView, new View.OnClickListener() { // from class: com.tt.miniapp.permission.ui.PhoneNumberAuthViewV2$createPhoneNumberItem$1$1$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                com_tt_miniapp_permission_ui_PhoneNumberAuthViewV2$createPhoneNumberItem$1$1$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
            }

            public final void com_tt_miniapp_permission_ui_PhoneNumberAuthViewV2$createPhoneNumberItem$1$1$1__onClick$___twin___(View view) {
                PhoneNumberItem phoneNumberItem2 = this.this$0.selectedPhoneItem;
                if (phoneNumberItem2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("selectedPhoneItem");
                    phoneNumberItem2 = null;
                }
                if (Intrinsics.areEqual(phoneNumberItem2, phoneNumberItem)) {
                    return;
                }
                PhoneNumberAuthViewV2 phoneNumberAuthViewV2 = this.this$0;
                PhoneNumberItem phoneNumberItem3 = phoneNumberItem;
                phoneNumberAuthViewV2.selectedPhoneItem = phoneNumberItem3;
                Iterator<PhoneNumberItem> it = phoneNumberAuthViewV2.phoneNumberItemList.iterator();
                while (it.hasNext()) {
                    PhoneNumberItem next = it.next();
                    next.changeSelectedStatus(Intrinsics.areEqual(next, phoneNumberItem3));
                }
            }

            public static void com_tt_miniapp_permission_ui_PhoneNumberAuthViewV2$createPhoneNumberItem$1$1$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(PhoneNumberAuthViewV2$createPhoneNumberItem$1$1$1 phoneNumberAuthViewV2$createPhoneNumberItem$1$1$1, View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_tt_miniapp_permission_ui_PhoneNumberAuthViewV2$createPhoneNumberItem$1$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(phoneNumberAuthViewV2$createPhoneNumberItem$1$1$1, view);
                } else {
                    OperateMonitor.onClick(view, phoneNumberAuthViewV2$createPhoneNumberItem$1$1$1.getClass().getName());
                    com_tt_miniapp_permission_ui_PhoneNumberAuthViewV2$createPhoneNumberItem$1$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(phoneNumberAuthViewV2$createPhoneNumberItem$1$1$1, view);
                }
            }

            public static void com_tt_miniapp_permission_ui_PhoneNumberAuthViewV2$createPhoneNumberItem$1$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(PhoneNumberAuthViewV2$createPhoneNumberItem$1$1$1 phoneNumberAuthViewV2$createPhoneNumberItem$1$1$1, View view) {
                String simpleName;
                phoneNumberAuthViewV2$createPhoneNumberItem$1$1$1.com_tt_miniapp_permission_ui_PhoneNumberAuthViewV2$createPhoneNumberItem$1$1$1__onClick$___twin___(view);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(phoneNumberAuthViewV2$createPhoneNumberItem$1$1$1.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.per.ui.PhoneNumberAuthViewV2$createPhoneNumberItem$1$1$1", "com_tt_miniapp_permission_ui_PhoneNumberAuthViewV2$createPhoneNumberItem$1$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        return phoneNumberItem;
    }
}
