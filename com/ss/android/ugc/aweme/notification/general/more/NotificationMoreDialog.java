package com.ss.android.ugc.aweme.notification.general.more;

import X.C0XNL;
import X.C1350505Ae;
import X.C1471505ig;
import X.C1866710yZG;
import X.C1867610yai;
import X.C205137158q;
import X.C205154159h;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS90S0100000_2;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lighten.core.ISmartImageView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.notification.disturb.NoticeConfigModel;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.socialnotice.bean.MessageExtraStruct;
import com.ss.android.ugc.aweme.socialnotice.bean.NoticeSubscribeStruct;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS354S0000000_2;
import kotlin.jvm.internal.ALambdaS527S0200000_2;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes23.dex */
public final class NotificationMoreDialog extends BottomSheetDialogFragment {
    public static final C1471505ig Companion = new C1471505ig();
    public String accountType;
    public String enterFrom;
    public boolean hasRead;
    public boolean isCurrentDndOrUnsubscribe;
    public boolean isMiniAppSubscribeNewLogic;
    public String menuSchema;
    public String menuText;
    public String messageExtraString;
    public MessageExtraStruct messageExtraStruct;
    public String messageFrom;
    public Map<String, String> mpCommonParam;
    public String nid;
    public String schema;
    public String subType;
    public String subTypeName;
    public Integer subTypeStatus;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public String name = "";
    public int type = -1;

    @JvmStatic
    public static final void openDialog(C205137158q c205137158q, Context context, BaseNotice baseNotice, String str, boolean z, int i, int i2, NoticeSubscribeStruct noticeSubscribeStruct, String str2, String str3, boolean z2, String str4, String str5, String str6, Integer num, String str7) {
        Companion.getClass();
        C1471505ig.LIZ(c205137158q, context, baseNotice, str, z, i, i2, noticeSubscribeStruct, str2, str3, z2, str4, str5, str6, num, str7);
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    private final void initCancel() {
        if (this.isMiniAppSubscribeNewLogic) {
            Map<String, String> mapEmptyMap = this.mpCommonParam;
            if (mapEmptyMap == null) {
                mapEmptyMap = MapsKt__MapsKt.emptyMap();
            }
            C1867610yai.LJIILIIL("cancel", mapEmptyMap);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.b5b), new ACListenerS40S0100000_2(this, 3268));
        C1350505Ae.LIZIZ(_$_findCachedViewById(R.id.b5b), String.valueOf(((DmtTextView) _$_findCachedViewById(R.id.b5b)).getText()));
    }

    private final void initIcon() {
        String string;
        if (this.isMiniAppSubscribeNewLogic) {
            Bundle arguments = getArguments();
            if (arguments == null || (string = arguments.getString("image_url")) == null) {
                string = "";
            }
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(string);
            lightenImageRequestBuilderLoad.callerId("NotificationMoreDialog_icon");
            lightenImageRequestBuilderLoad.into((ISmartImageView) _$_findCachedViewById(R.id.iv_icon));
            lightenImageRequestBuilderLoad.display();
            return;
        }
        ((ImageView) _$_findCachedViewById(R.id.iv_icon)).setVisibility(8);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void initCopy() {
        /*
            r5 = this;
            android.os.Bundle r1 = r5.getArguments()
            if (r1 == 0) goto L56
            java.lang.String r0 = "content"
            java.lang.String r4 = r1.getString(r0)
            if (r4 == 0) goto L57
            int r0 = r4.length()
            if (r0 == 0) goto L57
            r0 = 0
        L15:
            r3 = 2131408395(0x7f0ab60b, float:1.8437868E38)
            if (r0 != 0) goto L42
            boolean r0 = r5.isMiniAppSubscribeNewLogic
            if (r0 != 0) goto L42
            android.view.View r2 = r5._$_findCachedViewById(r3)
            Y.ACListenerS29S1100000_2 r1 = new Y.ACListenerS29S1100000_2
            r0 = 32
            r1.<init>(r5, r4, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r2, r1)
        L2c:
            android.view.View r1 = r5._$_findCachedViewById(r3)
            android.view.View r0 = r5._$_findCachedViewById(r3)
            com.bytedance.ies.dmt.ui.widget.DmtTextView r0 = (com.bytedance.ies.dmt.ui.widget.DmtTextView) r0
            java.lang.CharSequence r0 = r0.getText()
            java.lang.String r0 = java.lang.String.valueOf(r0)
            X.C1350505Ae.LIZIZ(r1, r0)
            return
        L42:
            android.view.View r0 = r5._$_findCachedViewById(r3)
            r1 = 8
            r0.setVisibility(r1)
            r0 = 2131372172(0x7f0a288c, float:1.83644E38)
            android.view.View r0 = r5._$_findCachedViewById(r0)
            r0.setVisibility(r1)
            goto L2c
        L56:
            r4 = 0
        L57:
            r0 = 1
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.notification.general.more.NotificationMoreDialog.initCopy():void");
    }

    private final void initDelete() {
        boolean z;
        String str = this.nid;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            _$_findCachedViewById(R.id._136_res_0x7f0ab67d).setVisibility(8);
            _$_findCachedViewById(R.id.flv).setVisibility(8);
        } else {
            if (this.isMiniAppSubscribeNewLogic) {
                Map<String, String> mapEmptyMap = this.mpCommonParam;
                if (mapEmptyMap == null) {
                    mapEmptyMap = MapsKt__MapsKt.emptyMap();
                }
                C1867610yai.LJIILIIL("delete", mapEmptyMap);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id._136_res_0x7f0ab67d), new ACListenerS40S0100000_2(this, 3269));
        }
        C1350505Ae.LIZIZ(_$_findCachedViewById(R.id._136_res_0x7f0ab67d), String.valueOf(((DmtTextView) _$_findCachedViewById(R.id._136_res_0x7f0ab67d)).getText()));
    }

    private final void initFeedback() {
        if (this.isMiniAppSubscribeNewLogic) {
            Map<String, String> mapEmptyMap = this.mpCommonParam;
            if (mapEmptyMap == null) {
                mapEmptyMap = MapsKt__MapsKt.emptyMap();
            }
            C1867610yai.LJIILIIL("feedback", mapEmptyMap);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.xaq), new ACListenerS40S0100000_2(this, 3270));
        } else {
            _$_findCachedViewById(R.id.xaq).setVisibility(8);
            _$_findCachedViewById(R.id.flx).setVisibility(8);
        }
        C1350505Ae.LIZIZ(_$_findCachedViewById(R.id.xaq), String.valueOf(((DmtTextView) _$_findCachedViewById(R.id.xaq)).getText()));
    }

    private final void initMenuSettings() {
        String string;
        if (C205154159h.LIZIZ(this.enterFrom) && StringExtKt.isNotNullOrEmpty(this.menuSchema) && StringExtKt.isNotNullOrEmpty(this.menuText)) {
            TextView textView = (TextView) _$_findCachedViewById(R.id._2os_res_0x7f0aba60);
            StringBuilder sb = StringBuilderCache.get();
            sb.append((char) 8220);
            sb.append(this.menuText);
            sb.append((char) 8221);
            Context context = getContext();
            if (context != null) {
                string = context.getString(R.string.__res_0x7f114684);
            } else {
                string = null;
            }
            sb.append(string);
            textView.setText(StringBuilderCache.release(sb));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id._2os_res_0x7f0aba60), new ACListenerS40S0100000_2(this, 3271));
            return;
        }
        _$_findCachedViewById(R.id.fly).setVisibility(8);
        _$_findCachedViewById(R.id._2os_res_0x7f0aba60).setVisibility(8);
    }

    private final void initSubscribeManagement() {
        if (this.isMiniAppSubscribeNewLogic) {
            Map<String, String> mapEmptyMap = this.mpCommonParam;
            if (mapEmptyMap == null) {
                mapEmptyMap = MapsKt__MapsKt.emptyMap();
            }
            C1867610yai.LJIILIIL("subscribe_message_manage", mapEmptyMap);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id._3b6_res_0x7f0abeae), new ACListenerS40S0100000_2(this, 3272));
        } else {
            _$_findCachedViewById(R.id._3b6_res_0x7f0abeae).setVisibility(8);
            _$_findCachedViewById(R.id.flz).setVisibility(8);
        }
        C1350505Ae.LIZIZ(_$_findCachedViewById(R.id._3b6_res_0x7f0abeae), String.valueOf(((DmtTextView) _$_findCachedViewById(R.id._3b6_res_0x7f0abeae)).getText()));
    }

    private final void initDisturb() {
        final NoticeSubscribeStruct noticeSubscribeStruct;
        boolean z;
        String name;
        Integer num;
        Bundle arguments = getArguments();
        if (arguments != null) {
            noticeSubscribeStruct = (NoticeSubscribeStruct) arguments.getParcelable("subscribe_struct");
        } else {
            noticeSubscribeStruct = null;
        }
        if (!C205154159h.LIZIZ(this.enterFrom) || !StringExtKt.isNotNullOrEmpty(this.subType) ? !(noticeSubscribeStruct == null || noticeSubscribeStruct.LIZIZ() != 1) : !((num = this.subTypeStatus) == null || num.intValue() != 1)) {
            z = true;
        } else {
            z = false;
        }
        this.isCurrentDndOrUnsubscribe = z;
        String str = "";
        if (!C205154159h.LIZIZ(this.enterFrom)) {
            if (noticeSubscribeStruct == null || (name = noticeSubscribeStruct.getName()) == null) {
                name = "";
            }
        } else {
            name = this.subTypeName;
        }
        if (!this.isMiniAppSubscribeNewLogic && ((noticeSubscribeStruct != null && !C205154159h.LIZIZ(this.enterFrom)) || (C205154159h.LIZIZ(this.enterFrom) && StringExtKt.isNotNullOrEmpty(this.subType)))) {
            _$_findCachedViewById(R.id.flw).setVisibility(0);
            _$_findCachedViewById(R.id._155_res_0x7f0ab6cc).setVisibility(0);
            if (C205154159h.LIZIZ(this.enterFrom) && StringExtKt.isNotNullOrEmpty(this.subType) && noticeSubscribeStruct != null && noticeSubscribeStruct.LIZIZ() == 1) {
                if (name != null) {
                    str = name;
                }
                updateDisturbStatus(str, true);
            } else {
                if (name != null) {
                    str = name;
                }
                updateDisturbStatus(str, this.isCurrentDndOrUnsubscribe);
            }
        } else {
            _$_findCachedViewById(R.id.flw).setVisibility(8);
            _$_findCachedViewById(R.id._155_res_0x7f0ab6cc).setVisibility(8);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id._155_res_0x7f0ab6cc), new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.notification.general.more.NotificationMoreDialog.initDisturb.1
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
                String name2;
                int iLIZ;
                String str2;
                String simpleName;
                NoticeSubscribeStruct noticeSubscribeStruct2;
                NotificationMoreDialog.this.dismiss();
                if (C205154159h.LIZIZ(NotificationMoreDialog.this.enterFrom) && StringExtKt.isNotNullOrEmpty(NotificationMoreDialog.this.subType) && (noticeSubscribeStruct2 = noticeSubscribeStruct) != null && noticeSubscribeStruct2.LIZIZ() == 1) {
                    Context context = NotificationMoreDialog.this.getContext();
                    if (context != null) {
                        NotificationMoreDialog notificationMoreDialog = NotificationMoreDialog.this;
                        PlatformAbility.LIZIZ.getLiveApi().LIZJ(context, context.getString(R.string.__res_0x7f113fe3), context.getString(R.string.__res_0x7f110b45), context.getString(R.string.__res_0x7f110b46), context.getString(R.string.__res_0x7f110b44), new ALambdaS833S0100000_2(notificationMoreDialog, 344), new ALambdaS527S0200000_2(notificationMoreDialog, context, 47));
                    }
                } else if ((noticeSubscribeStruct != null && !C205154159h.LIZIZ(NotificationMoreDialog.this.enterFrom)) || (C205154159h.LIZIZ(NotificationMoreDialog.this.enterFrom) && StringExtKt.isNotNullOrEmpty(NotificationMoreDialog.this.subType))) {
                    NotificationMoreDialog notificationMoreDialog2 = NotificationMoreDialog.this;
                    int i = !notificationMoreDialog2.isCurrentDndOrUnsubscribe ? 1 : 0;
                    String str3 = "";
                    if (!C205154159h.LIZIZ(notificationMoreDialog2.enterFrom)) {
                        NoticeSubscribeStruct noticeSubscribeStruct3 = noticeSubscribeStruct;
                        if (noticeSubscribeStruct3 == null || (name2 = noticeSubscribeStruct3.getName()) == null) {
                            name2 = "";
                        }
                    } else {
                        name2 = NotificationMoreDialog.this.subTypeName;
                    }
                    NoticeSubscribeStruct noticeSubscribeStruct4 = noticeSubscribeStruct;
                    if (noticeSubscribeStruct4 != null) {
                        iLIZ = noticeSubscribeStruct4.LIZ();
                    } else {
                        iLIZ = NotificationMoreDialog.this.type;
                    }
                    String str4 = NotificationMoreDialog.this.subType;
                    if (name2 != null) {
                        str3 = name2;
                    }
                    NoticeConfigModel.LJFF(iLIZ, i, str4, str3, true).subscribe(new AConsumerS90S0100000_2((Function1) AFLambdaS354S0000000_2.get$arr$(161), 94), new AConsumerS90S0100000_2(new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.notification.general.more.NotificationMoreDialog.initDisturb.1.3
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                            CrashlyticsWrapper.catchException(new RuntimeException(th));
                            return Unit.INSTANCE;
                        }
                    }, 94));
                    String strValueOf = String.valueOf(NotificationMoreDialog.this.type);
                    NotificationMoreDialog notificationMoreDialog3 = NotificationMoreDialog.this;
                    if (notificationMoreDialog3.isCurrentDndOrUnsubscribe) {
                        str2 = "recover";
                    } else {
                        str2 = "reject";
                    }
                    C1867610yai.LIZLLL(strValueOf, name2, str2, notificationMoreDialog3.subType, notificationMoreDialog3.subTypeName);
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(anonymousClass1.toString());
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
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.no.gen.mor.NotificationMoreDialog$initDisturb$1", "com_ss_android_ugc_aweme_notification_general_more_NotificationMoreDialog$initDisturb$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public BottomSheetDialog onCreateDialog(Bundle bundle) {
        Context context = getContext();
        Intrinsics.checkNotNull(context);
        return new BottomSheetDialog(context, R.style.__res_0x7f120674);
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this._$_findViewCache.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this._$_findViewCache.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    private final void updateDisturbStatus(String str, boolean z) {
        String strRelease;
        TextView textView = (TextView) _$_findCachedViewById(R.id._155_res_0x7f0ab6cc);
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("恢复“");
            sb.append(str);
            sb.append("”消息推送");
            strRelease = StringBuilderCache.release(sb);
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("不再接收“");
            sb2.append(str);
            sb2.append("”消息推送");
            strRelease = StringBuilderCache.release(sb2);
        }
        textView.setText(strRelease);
        Context context = getContext();
        if (context != null) {
            if (C205154159h.LIZIZ(this.enterFrom)) {
                ((TextView) _$_findCachedViewById(R.id._155_res_0x7f0ab6cc)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f062457));
            } else {
                ((TextView) _$_findCachedViewById(R.id._155_res_0x7f0ab6cc)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.TextReverse));
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        String string;
        int i;
        MessageExtraStruct messageExtraStruct;
        String string2;
        String string3;
        boolean z;
        String string4;
        String string5;
        boolean z2;
        String string6;
        String string7;
        String string8;
        String string9;
        Integer numValueOf;
        String string10;
        String string11;
        String str;
        String strLJI;
        String strLIZJ;
        String strLIZIZ;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            string = arguments.getString("nid");
        } else {
            string = null;
        }
        this.nid = string;
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            i = arguments2.getInt("type");
        } else {
            i = -1;
        }
        this.type = i;
        Bundle arguments3 = getArguments();
        if (arguments3 != null) {
            messageExtraStruct = (MessageExtraStruct) arguments3.getParcelable("message_extra_struct");
        } else {
            messageExtraStruct = null;
        }
        this.messageExtraStruct = messageExtraStruct;
        Bundle arguments4 = getArguments();
        if (arguments4 != null) {
            string2 = arguments4.getString("message_extra");
        } else {
            string2 = null;
        }
        this.messageExtraString = string2;
        Bundle arguments5 = getArguments();
        if (arguments5 != null) {
            string3 = arguments5.getString("schema");
        } else {
            string3 = null;
        }
        this.schema = string3;
        Bundle arguments6 = getArguments();
        if (arguments6 != null) {
            z = arguments6.getBoolean("is_mini_app_subscribe_new_logic");
        } else {
            z = false;
        }
        this.isMiniAppSubscribeNewLogic = z;
        Bundle arguments7 = getArguments();
        if (arguments7 != null) {
            string4 = arguments7.getString("enter_from");
        } else {
            string4 = null;
        }
        this.enterFrom = string4;
        Bundle arguments8 = getArguments();
        if (arguments8 != null) {
            string5 = arguments8.getString("account_type");
        } else {
            string5 = null;
        }
        this.accountType = string5;
        Bundle arguments9 = getArguments();
        if (arguments9 != null) {
            z2 = arguments9.getBoolean("has_read");
        } else {
            z2 = false;
        }
        this.hasRead = z2;
        Bundle arguments10 = getArguments();
        if (arguments10 != null) {
            string6 = arguments10.getString("message_from");
        } else {
            string6 = null;
        }
        this.messageFrom = string6;
        Bundle arguments11 = getArguments();
        if (arguments11 != null) {
            string7 = arguments11.getString("menu_schema");
        } else {
            string7 = null;
        }
        this.menuSchema = string7;
        Bundle arguments12 = getArguments();
        if (arguments12 != null) {
            string8 = arguments12.getString("menu_text");
        } else {
            string8 = null;
        }
        this.menuText = string8;
        Bundle arguments13 = getArguments();
        if (arguments13 != null) {
            string9 = arguments13.getString("sub_type");
        } else {
            string9 = null;
        }
        this.subType = string9;
        Bundle arguments14 = getArguments();
        if (arguments14 != null) {
            numValueOf = Integer.valueOf(arguments14.getInt("sub_type_status"));
        } else {
            numValueOf = null;
        }
        this.subTypeStatus = numValueOf;
        Bundle arguments15 = getArguments();
        if (arguments15 != null) {
            string10 = arguments15.getString("sub_type_name");
        } else {
            string10 = null;
        }
        this.subTypeName = string10;
        String str2 = "";
        if (this.isMiniAppSubscribeNewLogic) {
            String str3 = this.accountType;
            String str4 = this.enterFrom;
            boolean z3 = this.hasRead;
            String str5 = this.messageExtraString;
            String str6 = this.nid;
            String str7 = this.messageFrom;
            String str8 = this.schema;
            MessageExtraStruct messageExtraStruct2 = this.messageExtraStruct;
            if (messageExtraStruct2 != null) {
                strLJI = messageExtraStruct2.LJI();
            } else {
                strLJI = null;
            }
            String strValueOf = String.valueOf(this.type);
            MessageExtraStruct messageExtraStruct3 = this.messageExtraStruct;
            if (messageExtraStruct3 != null) {
                strLIZJ = messageExtraStruct3.LIZJ();
            } else {
                strLIZJ = null;
            }
            MessageExtraStruct messageExtraStruct4 = this.messageExtraStruct;
            if (messageExtraStruct4 != null) {
                strLIZIZ = messageExtraStruct4.LIZIZ();
            } else {
                strLIZIZ = null;
            }
            Pair[] pairArr = new Pair[12];
            pairArr[0] = TuplesKt.to("_param_for_special", "micro_app");
            if (str3 == null) {
                str3 = "";
            }
            pairArr[1] = TuplesKt.to("account_type", str3);
            if (strLIZJ == null) {
                strLIZJ = "";
            }
            pairArr[2] = TuplesKt.to("mp_name", strLIZJ);
            if (strLIZIZ == null) {
                strLIZIZ = "";
            }
            pairArr[3] = TuplesKt.to("mp_id", strLIZIZ);
            if (str4 == null) {
                str4 = "";
            }
            pairArr[4] = TuplesKt.to("enter_from", str4);
            pairArr[5] = TuplesKt.to("is_new", String.valueOf(!z3 ? 1 : 0));
            pairArr[6] = TuplesKt.to("message_extra", C1867610yai.LJFF(str5));
            if (str7 == null) {
                str7 = "";
            }
            pairArr[7] = TuplesKt.to("message_from", str7);
            if (str6 == null) {
                str6 = "";
            }
            pairArr[8] = TuplesKt.to("message_id", str6);
            pairArr[9] = TuplesKt.to("schema", C1867610yai.LJII(str8));
            if (strLJI == null) {
                strLJI = "";
            }
            pairArr[10] = TuplesKt.to("template_id", strLJI);
            if (strValueOf == null) {
                strValueOf = "";
            }
            pairArr[11] = TuplesKt.to("type_id", strValueOf);
            this.mpCommonParam = MapsKt__MapsKt.mapOf(pairArr);
        }
        Bundle arguments16 = getArguments();
        if (arguments16 == null || (string11 = arguments16.getString("name")) == null) {
            string11 = "";
        }
        this.name = string11;
        ((TextView) _$_findCachedViewById(R.id.tv_name)).setText(this.name);
        initIcon();
        initSubscribeManagement();
        initDelete();
        initFeedback();
        initCopy();
        initMenuSettings();
        initDisturb();
        initCancel();
        String strValueOf2 = String.valueOf(this.type);
        String str9 = this.name;
        boolean z4 = this.isCurrentDndOrUnsubscribe;
        String str10 = this.subType;
        String str11 = this.subTypeName;
        Pair[] pairArr2 = new Pair[3];
        if (strValueOf2 == null) {
            strValueOf2 = "";
        }
        pairArr2[0] = TuplesKt.to("type_id", strValueOf2);
        if (str9 == null) {
            str9 = "";
        }
        pairArr2[1] = TuplesKt.to("type_name", str9);
        if (z4) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        pairArr2[2] = TuplesKt.to("is_reject", str);
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr2);
        if (StringExtKt.isNotNullOrEmpty(str10)) {
            if (str10 == null) {
                str10 = "";
            }
            mapMutableMapOf.put("sub_type_id", StringsKt__StringsJVMKt.replace$default(str10, "notice_", "", false, 4, (Object) null));
            if (str11 != null) {
                str2 = str11;
            }
            mapMutableMapOf.put("sub_type_name", str2);
        }
        C1866710yZG.LJFF("official_message_popup_show", mapMutableMapOf);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d04f4, viewGroup, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
