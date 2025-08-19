package com.bytedance.ies.ugc.aweme.photos.detail.flow.card.photos.player;

import X.AbstractC1071590dso;
import X.C1071620dsr;
import X.C1071660dsv;
import X.C1663080tGp;
import X.C21629419e5;
import X.InterfaceC1665920tLP;
import X.InterfaceC2238708j8;
import Y.ADListenerS710S0100000_24;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.qcomponent.lifecycle.OwnerViewModelLazy;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.card.photos.player.LongPressPresenter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.discover.absettings.SearchLongPressPanelExp;
import com.ss.android.ugc.aweme.feed.long_press_panel.LongPressPanelLauncher;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.exp.LPPFunctionConfig;
import com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.subscene.LongPressPanelSubSceneEnum;
import com.ss.android.ugc.aweme.feed.model.LongPressDialogConfig;
import com.ss.android.ugc.aweme.feed.search_picture.ab.LongPressAddPictureSearchEntranceExperiment;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.OptionsDialogV2;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.ALambdaS961S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes18.dex */
public final class LongPressPresenter extends AbstractC1071590dso implements InterfaceC2238708j8<C21629419e5> {
    public InterfaceC1665920tLP i;
    public final OwnerViewModelLazy j = new OwnerViewModelLazy(Reflection.getOrCreateKotlinClass(C1071660dsv.class), new ALambdaS855S0100000_24(this, 72), null);
    public final OwnerViewModelLazy k = new OwnerViewModelLazy(Reflection.getOrCreateKotlinClass(C1663080tGp.class), new ALambdaS855S0100000_24(this, 73), null);

    @Override // X.AbstractC1077990e38
    public final void LJJIIJZLJL() {
    }

    @Override // X.InterfaceC2238708j8
    public void onInternalEvent(C21629419e5 event) {
        Intrinsics.checkNotNullParameter(event, "event");
    }

    @Override // X.AbstractC1077990e38
    public final void LJJIIZ() {
        InterfaceC1665920tLP interfaceC1665920tLPLIZIZ = C1071620dsr.LIZIZ(this);
        this.i = interfaceC1665920tLPLIZIZ;
        interfaceC1665920tLPLIZIZ.setLongClickListener(new View.OnLongClickListener() { // from class: X.0eNs
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    return LIZ(this, view);
                }
                OperateMonitor.onLongClick(view, ViewOnLongClickListenerC1090850eNs.class.getName());
                return LIZ(this, view);
            }

            public static boolean LIZ(ViewOnLongClickListenerC1090850eNs viewOnLongClickListenerC1090850eNs, View view) {
                int iHashCode;
                LongPressPanelSubSceneEnum longPressPanelSubSceneEnum;
                boolean z;
                String simpleName;
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",3,");
                        sb.append(viewOnLongClickListenerC1090850eNs.toString());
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
                    CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.ph.de.flo.car.ph.pl.LongPressPresenter$onInit$1", "com_bytedance_ies_ugc_aweme_photos_detail_flow_card_photos_player_LongPressPresenter$onInit$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                }
                if (((C1663080tGp) viewOnLongClickListenerC1090850eNs.a.k.getValue()).a) {
                    z = false;
                } else {
                    LongPressPresenter longPressPresenter = viewOnLongClickListenerC1090850eNs.a;
                    String eventType = longPressPresenter.LJJIJL().getEventType();
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    if ((SearchLongPressPanelExp.LIZ() || LPPFunctionConfig.LIZIZ()) && eventType != null && ((iHashCode = eventType.hashCode()) == 998835423 ? eventType.equals("general_search") : iHashCode == 1425879700 ? eventType.equals("search_result") : iHashCode == 1952297057 && eventType.equals("search_experience"))) {
                        longPressPanelSubSceneEnum = LongPressPanelSubSceneEnum.SEARCH_INNER;
                        linkedHashMap.put("is_inner", ProfileManager.VERSION);
                        String searchParams = longPressPresenter.LJJIJL().getSearchParams();
                        if (searchParams == null) {
                            searchParams = "";
                        }
                        linkedHashMap.put("search_params", searchParams);
                    } else {
                        longPressPanelSubSceneEnum = null;
                    }
                    LongPressDialogConfig.Builder builder = new LongPressDialogConfig.Builder();
                    builder.LIZJ(longPressPresenter.LJJJI());
                    builder.LJII(eventType);
                    builder.LJ();
                    builder.LJIIJJI(linkedHashMap);
                    Bundle bundle = new Bundle();
                    bundle.putString("flow_type", "2");
                    bundle.putInt("is_from_photo_detail", 1);
                    bundle.putInt("hide_pip", 1);
                    bundle.putInt("hide_listen_aweme", 1);
                    bundle.putInt("hide_clean_mode", 1);
                    builder.LJIIJ(bundle);
                    builder.LJJLIIIJILLIZJL(new ALambdaS961S0100000_24(longPressPresenter, 2));
                    LongPressDialogConfig longPressDialogConfig = new LongPressDialogConfig(builder);
                    LongPressPanelParams.Companion.StyleMode styleMode = LongPressPanelParams.b1;
                    LongPressPanelParams longPressPanelParamsLIZ = LongPressPanelParams.Companion.LIZ(longPressDialogConfig, null);
                    longPressPanelParamsLIZ.k = new ALambdaS908S0100000_24(longPressPresenter, 40);
                    longPressPanelParamsLIZ.l = new ADListenerS710S0100000_24(longPressPresenter, 1);
                    longPressPanelParamsLIZ.u = longPressPresenter.LJJIJL().getReferrerTrackNode();
                    if (longPressPanelSubSceneEnum != null) {
                        longPressPanelParamsLIZ.LJIIJ(longPressPanelSubSceneEnum);
                    }
                    longPressPanelParamsLIZ.n = new ALambdaS908S0100000_24(longPressPresenter, 39);
                    if (LongPressAddPictureSearchEntranceExperiment.LIZ()) {
                        longPressPanelParamsLIZ.M = new ALambdaS855S0100000_24(longPressPresenter, 70);
                        longPressPanelParamsLIZ.N = new ALambdaS855S0100000_24(longPressPresenter, 71);
                    }
                    LifecycleOwner lifecycleOwnerLJJJ = longPressPresenter.LJJJ();
                    Intrinsics.checkNotNull(lifecycleOwnerLJJJ, "null cannot be cast to non-null type androidx.fragment.app.Fragment");
                    if (!LongPressPanelLauncher.launch((Fragment) lifecycleOwnerLJJJ, longPressPanelParamsLIZ, longPressPresenter)) {
                        C1090960eO3 c1090960eO3 = OptionsDialogV2.Companion;
                        Context context = longPressPresenter.getContext();
                        c1090960eO3.getClass();
                        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(C1090960eO3.LIZIZ(context, longPressDialogConfig));
                    }
                    z = true;
                }
                Boolean boolValueOf = Boolean.valueOf(z);
                if (boolValueOf != null) {
                    return boolValueOf.booleanValue();
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        });
    }

    public final C1071660dsv LJJJJ() {
        return (C1071660dsv) this.j.getValue();
    }
}
