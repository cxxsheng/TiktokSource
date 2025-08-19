package com.ss.android.ugc.aweme.refactor.douyin.miniluna;

import X.C1088200eJb;
import X.C1092940eRF;
import X.InterfaceC1088230eJe;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.familiar.service.BrandService;
import com.ss.android.ugc.aweme.miniluna.share.ShareDouyinInfo;
import com.ss.android.ugc.aweme.share.improve.pkg.MiniLunaSharePackage;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.sharefeed.impl.ShareFeedImpl;
import com.ss.android.ugc.aweme.shareplatform.root.ChannelUiKey;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class LunaShareDailyChannel implements InterfaceC1088230eJe {
    public final String LIZ;

    @Override // X.InterfaceC1088230eJe
    public final ChannelKey LJFF() {
        return ChannelKey.lunaDaily;
    }

    @Override // X.InterfaceC1088230eJe
    public final ChannelUiKey LIZ() {
        if (Intrinsics.areEqual(this.LIZ, "music_card")) {
            return ChannelUiKey.COMMON_FILLED_TYPE_56;
        }
        return ChannelUiKey.COMMON_FULL_TYPE;
    }

    @Override // X.InterfaceC1088230eJe
    public final ShareChannelModel LIZIZ() {
        return ShareFeedImpl.LJJI().LIZJ("share_to_daily");
    }

    @Override // X.InterfaceC1088230eJe
    public final String LJI() {
        return BrandService.INSTANCE.getString("转发到{social_brand}");
    }

    @Override // X.InterfaceC1088230eJe
    public final C1088200eJb LJII() {
        return new C1088200eJb(R.drawable.__res_0x7f0830a2, null, null, 14);
    }

    public LunaShareDailyChannel(String str) {
        this.LIZ = str;
    }

    @Override // X.InterfaceC1088230eJe
    public final void LIZJ(LunaShareChannelModel lunaShareChannelModel) {
        LJIIIIZZ("show_share_to_diary", lunaShareChannelModel);
    }

    @Override // X.InterfaceC1088230eJe
    public final boolean LIZLLL(LunaShareChannelModel model) {
        MiniLunaSharePackage miniLunaSharePackage;
        C1092940eRF c1092940eRF;
        ShareDouyinInfo shareDouyinInfo;
        String storyMusicId;
        Intrinsics.checkNotNullParameter(model, "model");
        SharePackage sharePackageLJJ = model.LJJ();
        if ((sharePackageLJJ instanceof MiniLunaSharePackage) && (miniLunaSharePackage = (MiniLunaSharePackage) sharePackageLJJ) != null && (c1092940eRF = miniLunaSharePackage.a) != null && (shareDouyinInfo = c1092940eRF.LIZLLL) != null && (storyMusicId = shareDouyinInfo.getStoryMusicId()) != null && (!Intrinsics.areEqual(storyMusicId, "0"))) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x008e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // X.InterfaceC1088230eJe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJ(com.ss.android.ugc.aweme.refactor.douyin.miniluna.LunaShareChannelModel r14) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 270
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.refactor.douyin.miniluna.LunaShareDailyChannel.LJ(com.ss.android.ugc.aweme.refactor.douyin.miniluna.LunaShareChannelModel):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIIIIZZ(java.lang.String r13, com.ss.android.ugc.aweme.refactor.douyin.miniluna.LunaShareChannelModel r14) {
        /*
            r3 = 0
            if (r14 == 0) goto L2a
            com.ss.android.ugc.aweme.sharer.ui.SharePackage r6 = r14.LJJ()
        L7:
            boolean r0 = r6 instanceof com.ss.android.ugc.aweme.share.improve.pkg.MiniLunaSharePackage
            if (r0 == 0) goto L28
            com.ss.android.ugc.aweme.share.improve.pkg.MiniLunaSharePackage r6 = (com.ss.android.ugc.aweme.share.improve.pkg.MiniLunaSharePackage) r6
        Ld:
            java.lang.String r0 = "click_share_to_diary"
            r8 = r13
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r0)
            if (r0 == 0) goto L2c
            if (r6 == 0) goto La1
            android.os.Bundle r1 = r6.getExtras()
            if (r1 == 0) goto L2e
            java.lang.String r0 = "is_music_card"
            boolean r1 = r1.containsKey(r0)
            r0 = 1
            if (r1 != r0) goto L2e
            return
        L28:
            r6 = r3
            goto Ld
        L2a:
            r6 = r3
            goto L7
        L2c:
            if (r6 == 0) goto La1
        L2e:
            X.0eRF r7 = r6.a
            android.os.Bundle r1 = r6.getExtras()
            if (r1 == 0) goto La2
            com.ss.android.ugc.aweme.sharer.ui.utils.ExtraKey r0 = com.ss.android.ugc.aweme.sharer.ui.utils.ExtraKey.enterFrom
            java.lang.String r0 = r0.getValue()
            java.lang.String r5 = r1.getString(r0)
        L40:
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r4 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
            java.lang.String r1 = "enter_from"
            java.lang.String r0 = "single_song"
            r4.appendParam(r1, r0)
            java.lang.String r2 = "enter_method"
            java.lang.String r0 = "click_share_button"
            r4.appendParam(r2, r0)
            if (r7 == 0) goto L9f
            com.ss.android.ugc.aweme.miniluna.share.ShareDouyinInfo r0 = r7.LIZLLL
            if (r0 == 0) goto L9f
            java.lang.String r1 = r0.getStoryMusicId()
        L5c:
            java.lang.String r0 = "music_id"
            r4.appendParam(r0, r1)
            java.lang.String r0 = "music_detail"
            r4.appendParam(r2, r0)
            java.lang.String r1 = "share_to_story_type"
            if (r6 == 0) goto L9d
            android.os.Bundle r0 = r6.getExtras()
            if (r0 == 0) goto L9d
            java.lang.String r0 = r0.getString(r1)
        L74:
            r4.appendParam(r1, r0)
            java.lang.String r0 = "share_to_story_enter_from"
            r4.appendParam(r0, r5)
            java.util.Map r9 = r4.builder()
            X.0eSH r0 = X.C1093580eSH.LIZIZ
            X.0dm1 r0 = r0.LJFF()
            if (r14 == 0) goto L8c
            androidx.fragment.app.FragmentActivity r3 = r14.getActivity()
        L8c:
            r0.cacheMob(r3, r9)
            java.lang.String r10 = "com.ss.android.ugc.aweme.refactor.douyin.miniluna.LunaShareDailyChannel"
            java.lang.String r11 = "com.ss.android.ugc.aweme.refactor.douyin.miniluna.LunaShareDailyChannel"
            java.lang.String r12 = "mobShareLuna"
            java.lang.String r13 = "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/refactor/douyin/miniluna/LunaShareChannelModel;)V"
            java.lang.String r14 = "0"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r8, r9, r10, r11, r12, r13, r14)
            return
        L9d:
            r0 = r3
            goto L74
        L9f:
            r1 = r3
            goto L5c
        La1:
            r7 = r3
        La2:
            r5 = r3
            goto L40
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.refactor.douyin.miniluna.LunaShareDailyChannel.LJIIIIZZ(java.lang.String, com.ss.android.ugc.aweme.refactor.douyin.miniluna.LunaShareChannelModel):void");
    }
}
