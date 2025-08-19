package com.ss.android.ugc.aweme.panel.prop;

import X.C0GU1;
import X.C0GY1;
import X.C1024360ced;
import X.C1336120klT;
import X.C1337350knS;
import X.C1340540ksb;
import X.C2252381Cz3;
import android.os.Bundle;
import android.os.Message;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.dux.button.DuxButton;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.panel.BaseCollectAndRecordFeedPanel;
import com.ss.android.ugc.aweme.panel.prop.PropDetailFeedPanel;
import com.ss.android.ugc.aweme.services.external.ability.IAVEffectService;
import com.ss.android.ugc.aweme.social.camera.service.ISocialCameraFollowShootService;
import com.ss.android.ugc.aweme.sticker.model.NewFaceStickerBean;
import com.ss.android.ugc.aweme.sticker.model.NewFaceStickerListBean;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class PropDetailFeedPanel extends BaseCollectAndRecordFeedPanel {
    public List<? extends NewFaceStickerBean> r4;
    public C0GU1 s4;
    public final Lazy t4;
    public final WeakHandler.IHandler u4;
    public int v4;
    public boolean w4;
    public boolean x4;

    @Override // com.ss.android.ugc.aweme.panel.BaseCollectAndRecordFeedPanel, X.AbstractC1338620kpV, X.C0LMC, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, com.ss.android.ugc.aweme.feed.panel.IBaseListFragmentPanel, X.InterfaceC20053613Rr
    public /* bridge */ /* synthetic */ void onLogInfoEvent(long j, long j2, String str) {
        C1024360ced.LIZ(this, j, j2, str);
    }

    @Override // com.ss.android.ugc.aweme.panel.BaseCollectAndRecordFeedPanel
    public final int B() {
        return this.v4;
    }

    public final NewFaceStickerBean O() {
        List<? extends NewFaceStickerBean> list = this.r4;
        if (list != null) {
            return (NewFaceStickerBean) CollectionsKt___CollectionsKt.getOrNull(list, 0);
        }
        return null;
    }

    @Override // X.C0LMC, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final void onPageSelected() {
        super.onPageSelected();
        N();
        Q();
    }

    @Override // com.ss.android.ugc.aweme.panel.BaseCollectAndRecordFeedPanel
    public final void G() {
        NewFaceStickerBean newFaceStickerBeanO = O();
        if (newFaceStickerBeanO != null && newFaceStickerBeanO.isFavorite) {
            L();
        } else {
            M();
        }
    }

    @Override // com.ss.android.ugc.aweme.panel.BaseCollectAndRecordFeedPanel
    public final void A() {
        String str;
        super.A();
        NewFaceStickerBean newFaceStickerBeanO = O();
        if (newFaceStickerBeanO != null && (str = newFaceStickerBeanO.id) != null) {
            ((IAVEffectService.EffectPlatformLoader) this.t4.getValue()).load(new C1336120klT(this, true, str));
        }
        P(true);
    }

    @Override // com.ss.android.ugc.aweme.panel.BaseCollectAndRecordFeedPanel
    public final void I() {
        new C1337350knS(getActivity(), O(), this.r4, getCurrentAweme(), this.P2, this.T2, "prop_feed").LIZ(C());
    }

    @Override // com.ss.android.ugc.aweme.panel.BaseCollectAndRecordFeedPanel
    public final void K() {
        String str;
        super.K();
        NewFaceStickerBean newFaceStickerBeanO = O();
        if (newFaceStickerBeanO != null && (str = newFaceStickerBeanO.id) != null) {
            ((IAVEffectService.EffectPlatformLoader) this.t4.getValue()).load(new C1336120klT(this, false, str));
        }
        P(false);
    }

    public final void N() {
        DuxButton duxButton = this.H3;
        if (duxButton != null) {
            duxButton.setText(getContext().getResources().getString(R.string.__res_0x7f11820f));
        }
        DuxButton duxButton2 = this.H3;
        if (duxButton2 != null) {
            duxButton2.setIconResource(R.drawable.__res_0x7f081775);
        }
        DuxButton duxButton3 = this.P3;
        if (duxButton3 != null) {
            duxButton3.setIconResource(R.drawable.__res_0x7f081775);
        }
    }

    public final void Q() {
        C2252381Cz3 c2252381Cz3 = C2252381Cz3.LIZIZ;
        ISocialCameraFollowShootService iSocialCameraFollowShootServiceLJ = c2252381Cz3.LJ();
        Aweme currentAweme = getCurrentAweme();
        ISocialCameraFollowShootService.Page page = ISocialCameraFollowShootService.Page.PROP_DETAIL_FEED;
        boolean zLIZLLL = iSocialCameraFollowShootServiceLJ.LIZLLL(currentAweme, null, null, null, page);
        J(zLIZLLL);
        if (zLIZLLL) {
            c2252381Cz3.LJ().LJFF(this.P3, page);
        }
    }

    public final void P(boolean z) {
        String str;
        String aid;
        String authorUid;
        String str2;
        Aweme currentAweme = getCurrentAweme();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "prop_feed");
        NewFaceStickerBean newFaceStickerBeanO = O();
        String strLIZIZ = null;
        if (newFaceStickerBeanO != null) {
            str = newFaceStickerBeanO.id;
        } else {
            str = null;
        }
        eventMapBuilderNewBuilder.appendParam("prop_id", str);
        if (currentAweme != null) {
            aid = currentAweme.getAid();
        } else {
            aid = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        if (currentAweme != null) {
            authorUid = currentAweme.getAuthorUid();
        } else {
            authorUid = null;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
        eventMapBuilderNewBuilder.appendParam("previous_page", C1340540ksb.LIZ(this.P2).get("previous_page"));
        NewFaceStickerBean newFaceStickerBeanO2 = O();
        if (newFaceStickerBeanO2 != null) {
            strLIZIZ = C0GY1.LIZIZ(newFaceStickerBeanO2);
        }
        eventMapBuilderNewBuilder.appendParam("aigc_type", strLIZIZ);
        if (z) {
            str2 = "favourite_prop";
        } else {
            str2 = "cancel_favourite_prop";
        }
        TrackerAttributionWrapper.LJFF(str2, eventMapBuilderNewBuilder.builder(), F(currentAweme), "com.ss.android.ugc.aweme.panel.prop.PropDetailFeedPanel", "com.ss.android.ugc.aweme.panel.prop.PropDetailFeedPanel", "mobCollect", "(Z)V");
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x008d  */
    @Override // com.ss.android.ugc.aweme.panel.BaseCollectAndRecordFeedPanel, X.AbstractC1338620kpV
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View z(android.widget.RelativeLayout r8) {
        /*
            r7 = this;
            android.os.Bundle r2 = r7.T2
            r3 = 0
            if (r2 == 0) goto Laf
            java.lang.String r1 = "sticker_id"
            java.lang.String r0 = ""
            java.lang.String r6 = r2.getString(r1, r0)
        Ld:
            boolean r0 = android.text.TextUtils.isEmpty(r6)
            r2 = 0
            if (r0 != 0) goto L30
            kotlin.jvm.internal.Intrinsics.checkNotNull(r6)
            X.0cEz r5 = X.C1008460cEz.LIZIZ()
            com.bytedance.common.utility.collection.WeakHandler r4 = new com.bytedance.common.utility.collection.WeakHandler
            com.bytedance.common.utility.collection.WeakHandler$IHandler r0 = r7.u4
            r4.<init>(r0)
            java.lang.String r0 = "PropDetailFeedPanel_querySticker"
            com.bytedance.qmi.handler.base.QmiHandler.setName2(r4, r0)
            Y.ACallableS12S1000000_28 r1 = new Y.ACallableS12S1000000_28
            r0 = 1
            r1.<init>(r6, r0)
            r5.LIZ(r4, r1, r2)
        L30:
            android.view.View r5 = super.z(r8)
            android.os.Bundle r1 = r7.T2
            if (r1 == 0) goto Lad
            java.lang.String r0 = "panel_single_btn"
            java.lang.String r0 = r1.getString(r0)
        L3e:
            java.lang.String r4 = "1"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r0)
            if (r0 == 0) goto L4f
            android.widget.LinearLayout r1 = r7.o3
            if (r1 == 0) goto L4f
            r0 = 8
            r1.setVisibility(r0)
        L4f:
            android.os.Bundle r1 = r7.T2
            if (r1 == 0) goto Lab
            java.lang.String r0 = "prefered_pick_btn_title"
            java.lang.String r1 = r1.getString(r0)
        L59:
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 != 0) goto L6d
            com.bytedance.dux.button.DuxButton r0 = r7.H3
            if (r0 == 0) goto L66
            r0.setText(r1)
        L66:
            com.bytedance.dux.button.DuxButton r0 = r7.H3
            if (r0 == 0) goto L6d
            r0.setIcon(r3)
        L6d:
            android.os.Bundle r0 = r7.T2
            java.lang.String r1 = "prop_as_template_style"
            if (r0 == 0) goto La9
            java.lang.String r0 = r0.getString(r1)
        L77:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r0)
            if (r0 != 0) goto L8d
            android.os.Bundle r0 = r7.T2
            if (r0 == 0) goto L85
            java.lang.String r3 = r0.getString(r1)
        L85:
            java.lang.String r0 = "2"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r3)
            if (r0 == 0) goto L8e
        L8d:
            r2 = 1
        L8e:
            r7.w4 = r2
            r7.N()
            r7.Q()
            boolean r0 = r7.w4
            if (r0 == 0) goto La8
            com.bytedance.dux.button.DuxButton r2 = r7.H3
            if (r2 == 0) goto La8
            Y.ACListenerS25S0200000_12 r1 = new Y.ACListenerS25S0200000_12
            r0 = 23
            r1.<init>(r2, r7, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r2, r1)
        La8:
            return r5
        La9:
            r0 = r3
            goto L77
        Lab:
            r1 = r3
            goto L59
        Lad:
            r0 = r3
            goto L3e
        Laf:
            r6 = r3
            goto Ld
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.panel.prop.PropDetailFeedPanel.z(android.widget.RelativeLayout):android.view.View");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PropDetailFeedPanel(FeedParam feedParam, Bundle bundle) {
        List list;
        super(feedParam, bundle);
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        Serializable serializable = bundle.getSerializable("feed_data_sticker_model");
        ArrayList arrayList = null;
        if ((serializable instanceof List) && (list = (List) serializable) != null) {
            arrayList = new ArrayList();
            for (Object obj : list) {
                if ((obj instanceof NewFaceStickerBean) && obj != null) {
                    arrayList.add(obj);
                }
            }
        }
        this.r4 = arrayList;
        this.t4 = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 72));
        this.u4 = new WeakHandler.IHandler() { // from class: X.0klU
            @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
            public final void handleMsg(Message msg) {
                String string;
                String str;
                Intrinsics.checkNotNullParameter(msg, "msg");
                if (msg.what == 0) {
                    Object obj2 = msg.obj;
                    if (obj2 instanceof NewFaceStickerListBean) {
                        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.sticker.model.NewFaceStickerListBean");
                        PropDetailFeedPanel propDetailFeedPanel = this.a;
                        propDetailFeedPanel.r4 = ((NewFaceStickerListBean) obj2).mStickers;
                        if (!propDetailFeedPanel.x4) {
                            propDetailFeedPanel.x4 = true;
                            Bundle bundle2 = propDetailFeedPanel.T2;
                            if (bundle2 != null) {
                                string = bundle2.getString("shoot_enter_from");
                            } else {
                                string = null;
                            }
                            if (Intrinsics.areEqual("pitaya24_bigdragon", string) || Intrinsics.areEqual("pitaya24_luckycards", string) || Intrinsics.areEqual("pitaya24_dragonball", string)) {
                                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                                eventMapBuilderNewBuilder.appendParam("enter_from", string);
                                NewFaceStickerBean newFaceStickerBeanO = propDetailFeedPanel.O();
                                if (newFaceStickerBeanO == null || (str = newFaceStickerBeanO.id) == null) {
                                    str = "";
                                }
                                eventMapBuilderNewBuilder.appendParam("prop_id", str);
                                TrackerAttributionWrapper.mobClickHelperOnEventV3("sf_enter_prop_detail_feed", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.panel.prop.PropDetailFeedPanel", "com.ss.android.ugc.aweme.panel.prop.PropDetailFeedPanel", "mobShowPitaya", "()V", "0");
                            }
                        }
                    }
                }
            }
        };
        this.v4 = R.string.__res_0x7f1123d1;
    }
}
