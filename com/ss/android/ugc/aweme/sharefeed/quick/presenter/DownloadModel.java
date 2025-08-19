package com.ss.android.ugc.aweme.sharefeed.quick.presenter;

import X.C1081400e8d;
import X.C1085200eEl;
import X.C1085280eEt;
import X.C1088140eJV;
import X.C1088300eJl;
import X.C1088580eKD;
import X.C1088590eKE;
import X.C1HEQ;
import X.C20722815wF;
import X.C21629519e6;
import X.InterfaceC1081140e8D;
import X.InterfaceC1082590eAY;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.bizlogic.diffusion.sharepanel.SharePanelDownloadBtnPositionExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.privacy.model.ActionStatus;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.sharePlatformApi.SceneType;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelItem;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes18.dex */
public final class DownloadModel extends ShareChannelModel {
    public static final List<? extends InterfaceC1082590eAY> w = CollectionsKt__CollectionsKt.listOf((Object[]) new SceneType[]{SceneType.forward, SceneType.longVideo, SceneType.xiGua, SceneType.timerAweme, SceneType.others, SceneType.isprivate, SceneType.knowledge, SceneType.friendVisible, SceneType.privacyAwemeOrAuthor});
    public final ChannelKey u = ChannelKey.download;
    public final int v = 3;

    @Override // X.AbstractC1069140dor
    public final InterfaceC1081140e8D LJIIJ() {
        return this.u;
    }

    @Override // X.AbstractC1069140dor
    public final Class<? extends ShareChannelItem> LJIILIIL() {
        return DownloadItem.class;
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final int LJIIZILJ() {
        return this.v;
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final C1HEQ LJJI() {
        return new C1HEQ("default", R.drawable.__res_0x7f08530b, R.drawable.__res_0x7f08530b);
    }

    @Override // X.InterfaceC1088310eJm
    public final C1HEQ getIcon() {
        return new C1HEQ("default", R.drawable.__res_0x7f08592e, R.drawable.__res_0x7f08592d);
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel, X.InterfaceC1088310eJm
    public final C1HEQ LIZLLL() {
        return new C1HEQ("default", R.drawable.__res_0x7f082b4a, R.color.__res_0x7f0601ae, R.color.__res_0x7f0601ad);
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final C1HEQ LJIJJ() {
        return new C1HEQ("default", R.drawable.__res_0x7f082b48, R.color.__res_0x7f06028a, R.color.__res_0x7f060289);
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final C1HEQ LJJII() {
        return new C1HEQ("default", R.drawable.__res_0x7f082b4b, R.color.__res_0x7f0601ae, R.color.__res_0x7f0601ad);
    }

    @Override // X.AbstractC1069140dor
    public final boolean LJI() {
        boolean z;
        Aweme awemeLIZ = C1081400e8d.LIZ(this);
        InterfaceC1082590eAY interfaceC1082590eAY = this.k;
        if (!C1085280eEt.LIZ(w, interfaceC1082590eAY)) {
            return false;
        }
        C20722815wF c20722815wF = C20722815wF.LIZIZ;
        C1088580eKD c1088580eKD = new C1088580eKD(awemeLIZ);
        if (interfaceC1082590eAY == SceneType.longVideo) {
            z = true;
        } else {
            z = false;
        }
        c1088580eKD.LIZJ = z;
        if (c20722815wF.LJII(new C1088590eKE(c1088580eKD)).LIZ == ActionStatus.HIDDEN) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final C1088300eJl LJJIIJ() {
        if (!C21629519e6.LJJJJLL(C1081400e8d.LIZ(this))) {
            Lazy lazy = SharePanelDownloadBtnPositionExp.LIZ;
            int iIntValue = ((Number) SharePanelDownloadBtnPositionExp.LIZ.getValue()).intValue();
            if (iIntValue > 0) {
                int i = iIntValue - 1;
                return new C1088300eJl(C1088140eJV.LIZIZ.LIZLLL(i, -1000000, Integer.valueOf(i)), "android_sort_download_btn_for_guest_video");
            }
        }
        return super.LJJIIJ();
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final C1085200eEl LJIJJLI() {
        List<ImageUrlStruct> list;
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult();
            Aweme awemeLIZIZ = C1081400e8d.LIZIZ(this);
            if (awemeLIZIZ.getAwemeType() == 68 && (list = awemeLIZIZ.images) != null && list.size() == 1) {
                return new C1085200eEl(R.string.__res_0x7f116714, "save_to_album");
            }
            return new C1085200eEl(R.string.__res_0x7f117776, "default");
        }
        callScope.getCallResult();
        throw new KotlinNothingValueException();
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00a5  */
    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.aweme.sharer.ui.SheetAction LJIILL() {
        /*
            r13 = this;
            com.ss.android.ugc.aweme.sharer.ui.SharePackage r0 = r13.LJJ()
            java.lang.String r6 = ""
            if (r0 == 0) goto L1b
            android.os.Bundle r1 = r0.getExtras()
            if (r1 == 0) goto L1b
            com.ss.android.ugc.aweme.sharer.ui.utils.ExtraKey r0 = com.ss.android.ugc.aweme.sharer.ui.utils.ExtraKey.enterFrom
            java.lang.String r0 = r0.getValue()
            java.lang.String r0 = r1.getString(r0, r6)
            if (r0 == 0) goto L1b
            r6 = r0
        L1b:
            X.0LvQ r1 = X.C1994307ko.b
            androidx.fragment.app.FragmentActivity r0 = r13.getActivity()
            r1.getClass()
            com.ss.android.ugc.aweme.feed.param.FeedParam r0 = X.C562730LvQ.LIZ(r0)
            java.lang.String r1 = r0.getEventType()
            java.lang.String r0 = "offline_mode"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            r2 = 1
            if (r0 == 0) goto L4f
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = X.C1081400e8d.LIZ(r13)
            java.lang.String r3 = r0.getAid()
            if (r3 == 0) goto L4f
            int r0 = com.ss.android.ugc.aweme.experiment.OfflineABConfig.LIZ()
            if (r0 == r2) goto L4c
            int r1 = com.ss.android.ugc.aweme.experiment.OfflineABConfig.LIZ()
            r0 = 2
            if (r1 != r0) goto L4f
        L4c:
            X.C20187213s3.LJIIJJI(r3)
        L4f:
            X.0eB5 r0 = r13.p
            if (r0 == 0) goto La7
            int r10 = r0.LJI()
        L57:
            X.0eAY r11 = r13.k
            com.ss.android.ugc.aweme.share.ShareActionService r3 = com.ss.android.ugc.aweme.share.ShareActionImpl.LJJJLIIL()
            androidx.fragment.app.FragmentActivity r4 = r13.getActivity()
            com.ss.android.ugc.aweme.feed.model.Aweme r1 = X.C1081400e8d.LIZ(r13)
            boolean r0 = r1.isForwardAweme()
            if (r0 == 0) goto La5
            boolean r0 = r1.isReversionForwardAweme()
            if (r0 == 0) goto La5
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r1.getForwardItem()
            if (r0 == 0) goto La5
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r1.getForwardItem()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            boolean r0 = r0.isDelete()
            if (r0 != 0) goto La5
            com.ss.android.ugc.aweme.feed.model.Aweme r5 = r1.getForwardItem()
            if (r5 == 0) goto La5
            r5.setInnerForwardAweme(r2)
            java.lang.String r0 = r1.getAuthorUid()
            r5.setRepostUserId(r0)
            java.lang.String r0 = r1.getAid()
            r5.setRepostGroupId(r0)
        L9b:
            r8 = 0
            r7 = 1
            java.lang.String r9 = "click_download_icon"
            r12 = r8
            com.ss.android.ugc.aweme.share.improve.action.DownloadAction r0 = r3.LJJJ(r4, r5, r6, r7, r8, r9, r10, r11, r12)
            return r0
        La5:
            r5 = r1
            goto L9b
        La7:
            r10 = -1
            goto L57
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sharefeed.quick.presenter.DownloadModel.LJIILL():com.ss.android.ugc.aweme.sharer.ui.SheetAction");
    }
}
