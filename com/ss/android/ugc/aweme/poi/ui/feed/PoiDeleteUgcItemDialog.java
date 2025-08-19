package com.ss.android.ugc.aweme.poi.ui.feed;

import X.C08T0;
import X.C0XNL;
import X.C1494205mL;
import Y.AConsumerS129S0100000_42;
import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatDialog;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.poi.api.PoiCommentApi;
import com.ss.android.ugc.aweme.poi.model.feed.PoiSimpleUserStruct;
import com.ss.android.ugc.aweme.poi.model.feed.PoiUgcFeedItem;
import com.ss.android.ugc.aweme.poi.model.feed.UserInfo;
import com.ss.android.ugc.aweme.poi.ugc.response.UpdateRateAnonymousOption;
import com.ss.android.ugc.aweme.prefetch.newsdk.PrefetchManager;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.ALambdaS926S0100000_42;

/* loaded from: classes38.dex */
public final class PoiDeleteUgcItemDialog extends AppCompatDialog {
    public static final C08T0 Companion = new Object() { // from class: X.08T0
    };
    public final Activity activity;
    public final Function1<Integer, Unit> clickCallback;
    public final PoiUgcFeedItem poiUgcFeedItem;
    public final Function1<Integer, Unit> successCallback;

    private final void setDialogStyle() {
        Window window = getWindow();
        if (window != null) {
            window.setLayout(-1, -2);
            window.setGravity(17);
            window.getAttributes().gravity = 17;
        }
        setCanceledOnTouchOutside(true);
    }

    private final void initView() {
        if (!this.poiUgcFeedItem.isAnonymous()) {
            ((TextView) findViewById(R.id.r28)).setText(this.activity.getString(R.string.__res_0x7f1168fd));
            ((TextView) findViewById(R.id.content)).setText(this.activity.getString(R.string.__res_0x7f1168fa));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.r28), new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.poi.ui.feed.PoiDeleteUgcItemDialog.initView.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, AnonymousClass1.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(AnonymousClass1 anonymousClass1, View view) {
                String uid;
                String nickName;
                PoiSimpleUserStruct basicInfo;
                PoiSimpleUserStruct basicInfo2;
                String simpleName = null;
                if (!PoiDeleteUgcItemDialog.this.poiUgcFeedItem.isAnonymous()) {
                    PoiDeleteUgcItemDialog.this.clickCallback.invoke(Integer.valueOf(RateOperationType.UPDATE_ANONYMOUS_STATUS.ordinal()));
                    PoiDeleteUgcItemDialog.this.dismiss();
                    PrefetchManager.LIZ.evictAll();
                    PoiCommentApi.LIZ.getClass();
                    PoiCommentApi poiCommentApiLIZ = C1494205mL.LIZ();
                    String strValueOf = String.valueOf(PoiDeleteUgcItemDialog.this.poiUgcFeedItem.getItemId());
                    UserInfo userInfo = PoiDeleteUgcItemDialog.this.poiUgcFeedItem.getUserInfo();
                    if (userInfo != null && (basicInfo2 = userInfo.getBasicInfo()) != null) {
                        uid = basicInfo2.getUid();
                    } else {
                        uid = null;
                    }
                    UserInfo userInfo2 = PoiDeleteUgcItemDialog.this.poiUgcFeedItem.getUserInfo();
                    if (userInfo2 != null && (basicInfo = userInfo2.getBasicInfo()) != null) {
                        nickName = basicInfo.getNickName();
                    } else {
                        nickName = null;
                    }
                    poiCommentApiLIZ.updateAnonymousStatus(strValueOf, uid, nickName, UpdateRateAnonymousOption.SET.getValue()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS129S0100000_42((Function1) new ALambdaS926S0100000_42(PoiDeleteUgcItemDialog.this, 442), 86), new AConsumerS129S0100000_42((Function1) new ALambdaS926S0100000_42(PoiDeleteUgcItemDialog.this, 443), 86));
                } else {
                    PoiDeleteUgcItemDialog.this.clickCallback.invoke(Integer.valueOf(RateOperationType.CANCEL.ordinal()));
                    PoiDeleteUgcItemDialog.this.dismiss();
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(anonymousClass1.toString());
                        sb.append(',');
                        if (view != null) {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.ui.f.PoiDeleteUgcItemDialog$initView$1", "com_ss_android_ugc_aweme_poi_ui_feed_PoiDeleteUgcItemDialog$initView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.udj), new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.poi.ui.feed.PoiDeleteUgcItemDialog.initView.2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, AnonymousClass2.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(AnonymousClass2 anonymousClass2, View view) {
                String simpleName;
                PoiDeleteUgcItemDialog.this.clickCallback.invoke(Integer.valueOf(RateOperationType.DELETE_RATE.ordinal()));
                PoiDeleteUgcItemDialog.this.dismiss();
                PrefetchManager.LIZ.evictAll();
                PoiCommentApi.LIZ.getClass();
                C1494205mL.LIZ().deletePoiTagRate(String.valueOf(PoiDeleteUgcItemDialog.this.poiUgcFeedItem.getItemId())).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS129S0100000_42((Function1) new ALambdaS888S0100000_4(PoiDeleteUgcItemDialog.this, 641), 86), new AConsumerS129S0100000_42((Function1) new ALambdaS926S0100000_42(PoiDeleteUgcItemDialog.this, 444), 86));
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(anonymousClass2.toString());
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
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.ui.f.PoiDeleteUgcItemDialog$initView$2", "com_ss_android_ugc_aweme_poi_ui_feed_PoiDeleteUgcItemDialog$initView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d2956);
        setDialogStyle();
        initView();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PoiDeleteUgcItemDialog(Activity activity, PoiUgcFeedItem poiUgcFeedItem, Function1<? super Integer, Unit> function1, Function1<? super Integer, Unit> function12) {
        super(activity, R.style.__res_0x7f120a16);
        this.activity = activity;
        this.poiUgcFeedItem = poiUgcFeedItem;
        this.clickCallback = function1;
        this.successCallback = function12;
    }
}
