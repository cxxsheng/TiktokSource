package com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.entrylimit;

import X.AbstractC678040Qbv;
import X.C0XNL;
import X.C1707880uR5;
import X.C1832960xgp;
import X.C1832970xgq;
import X.C1833050xgy;
import X.C20433614qh;
import X.C397450FbQ;
import X.C399500Fej;
import X.C399510Fek;
import X.C679380Qe5;
import Y.ACListenerS14S1200000_34;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.SwitchCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.GroupManageSettingsInfo;
import com.bytedance.im.core.model.IMError;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.service.model.SwitchType;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.views.RoundedLinearLayout;
import defpackage.v2;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes31.dex */
public final class GroupSettingSwitchGroup extends AbstractC678040Qbv {
    public Map<Integer, View> a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;

    private final RoundedLinearLayout getContentContainer() {
        return (RoundedLinearLayout) this.c.getValue();
    }

    private final DmtTextView getTitleTv() {
        return (DmtTextView) this.b.getValue();
    }

    public final HashMap<SwitchType, C679380Qe5> getSwitchMap() {
        return (HashMap) this.d.getValue();
    }

    public final View E1(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.a.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.a.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // X.AbstractC678040Qbv, androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.gr.im.bu.set.ui.entrylimit.GroupSettingSwitchGroup", "com_ss_android_ugc_aweme_im_group_impl_business_setting_ui_entrylimit_GroupSettingSwitchGroup_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupSettingSwitchGroup(Context context) {
        super(context, null, 6, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
        View.inflate(getContext(), R.layout.__res_0x7f0d14f4, this);
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 377));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 376));
        this.d = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(367));
    }

    @Override // X.AbstractC678040Qbv
    public final void D1(C1832960xgp currentMenu, final String conversationId, Function3<? super C1832960xgp, ? super String, ? super Function0<Unit>, Unit> valueModifyListener, Function1<? super String, String> currentValueProvider, Function0<String> limitJsonStringProvider) throws NumberFormatException {
        TextView textView;
        Intrinsics.checkNotNullParameter(currentMenu, "currentMenu");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(valueModifyListener, "valueModifyListener");
        Intrinsics.checkNotNullParameter(currentValueProvider, "currentValueProvider");
        Intrinsics.checkNotNullParameter(limitJsonStringProvider, "limitJsonStringProvider");
        if (StringsKt__StringsKt.isBlank(conversationId)) {
            return;
        }
        List<Integer> type = CollectionsKt__CollectionsKt.mutableListOf(7, 8);
        C399500Fej c399500FejLIZ = C399510Fek.LIZ();
        long j = Long.parseLong(conversationId);
        IRequestListener<GroupManageSettingsInfo> iRequestListener = new IRequestListener<GroupManageSettingsInfo>() { // from class: X.0xgw
            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onFailure(IMError iMError) {
                IMLog.i("getGroupManageInfo Fail");
            }

            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onSuccess(GroupManageSettingsInfo groupManageSettingsInfo) {
                int i;
                boolean z;
                GroupManageSettingsInfo groupManageSettingsInfo2 = groupManageSettingsInfo;
                C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
                int i2 = -1;
                if (groupManageSettingsInfo2 != null) {
                    i = groupManageSettingsInfo2.LIZLLL;
                } else {
                    i = -1;
                }
                String str = conversationId;
                Keva keva = c1754050vdYLJ.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("key_disable_adv_join");
                sb.append(str);
                keva.storeInt(StringBuilderCache.release(sb), i);
                C1754050vdY c1754050vdYLJ2 = C1754050vdY.LJ();
                if (groupManageSettingsInfo2 != null) {
                    i2 = groupManageSettingsInfo2.LJ;
                }
                String str2 = conversationId;
                Keva keva2 = c1754050vdYLJ2.LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("key_disable_hufen_join");
                sb2.append(str2);
                keva2.storeInt(StringBuilderCache.release(sb2), i2);
                C679380Qe5 c679380Qe5 = this.getSwitchMap().get(SwitchType.DISABLE_ADV);
                boolean z2 = true;
                if (c679380Qe5 != null) {
                    if (groupManageSettingsInfo2 != null && groupManageSettingsInfo2.LIZLLL == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    c679380Qe5.setSwitchCheck(z);
                }
                C679380Qe5 c679380Qe52 = this.getSwitchMap().get(SwitchType.DISABLE_HUFEN);
                if (c679380Qe52 != null) {
                    if (groupManageSettingsInfo2 == null || groupManageSettingsInfo2.LJ != 0) {
                        z2 = false;
                    }
                    c679380Qe52.setSwitchCheck(z2);
                }
            }
        };
        c399500FejLIZ.getClass();
        Intrinsics.checkNotNullParameter(type, "type");
        C20433614qh.LJIIL().getGroupManageSettingInfo(j, type, iRequestListener, false);
        List<C397450FbQ> listLJIIIIZZ = currentMenu.LJIIIIZZ();
        if (listLJIIIIZZ != null) {
            for (C397450FbQ c397450FbQ : listLJIIIIZZ) {
                if (!(c397450FbQ instanceof C1832970xgq)) {
                    return;
                }
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                C679380Qe5 c679380Qe5 = new C679380Qe5(context);
                C1833050xgy c1833050xgy = new C1833050xgy();
                C1832970xgq c1832970xgq = (C1832970xgq) c397450FbQ;
                String strLIZIZ = c1832970xgq.LIZIZ();
                if (strLIZIZ == null) {
                    strLIZIZ = "";
                }
                c1833050xgy.LIZ = strLIZIZ;
                String str = c1832970xgq.LJ;
                Intrinsics.checkNotNullParameter(str, "<set-?>");
                c1833050xgy.LIZIZ = str;
                c1833050xgy.LIZJ = c1832970xgq.LJFF;
                if (StringsKt__StringsKt.isBlank(c1833050xgy.LIZIZ) && (textView = c679380Qe5.b) != null) {
                    C1707880uR5.LIZLLL(textView);
                }
                SwitchCompat switchCompat = c679380Qe5.c;
                if (switchCompat != null) {
                    switchCompat.setChecked(c1833050xgy.LIZJ);
                }
                TextView textView2 = c679380Qe5.a;
                if (textView2 != null) {
                    textView2.setText(c1833050xgy.LIZ);
                }
                TextView textView3 = c679380Qe5.b;
                if (textView3 != null) {
                    textView3.setText(c1833050xgy.LIZIZ);
                }
                HashMap<SwitchType, C679380Qe5> switchMap = getSwitchMap();
                SwitchType switchType = c1832970xgq.LJI;
                Intrinsics.checkNotNull(switchType);
                switchMap.put(switchType, c679380Qe5);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c679380Qe5, new ACListenerS14S1200000_34(c397450FbQ, conversationId, c679380Qe5, 1));
                getContentContainer().addView(c679380Qe5);
            }
        }
        getTitleTv().setText(currentMenu.LJI());
    }
}
