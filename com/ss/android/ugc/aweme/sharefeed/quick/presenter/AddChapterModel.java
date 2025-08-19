package com.ss.android.ugc.aweme.sharefeed.quick.presenter;

import X.C1081400e8d;
import X.C1085200eEl;
import X.C1085280eEt;
import X.C19UF;
import X.C1HEQ;
import X.C21629519e6;
import X.InterfaceC1081140e8D;
import X.InterfaceC1082590eAY;
import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.share.ShareActionImpl;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.sharePlatformApi.SceneType;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelItem;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SheetAction;
import com.ss.android.ugc.aweme.sharer.ui.utils.ExtraKey;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class AddChapterModel extends ShareChannelModel {
    public static final List<? extends InterfaceC1082590eAY> w = CollectionsKt__CollectionsKt.listOf((Object[]) new SceneType[]{SceneType.isprivate, SceneType.others, SceneType.meteor});
    public final ChannelKey u = ChannelKey.addChapter;
    public final int v = 3;

    @Override // X.AbstractC1069140dor
    public final InterfaceC1081140e8D LJIIJ() {
        return this.u;
    }

    @Override // X.AbstractC1069140dor
    public final Class<? extends ShareChannelItem> LJIILIIL() {
        return AddChapterItem.class;
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final int LJIIZILJ() {
        return this.v;
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final SheetAction LJIILL() {
        return ShareActionImpl.LJJJLIIL().LJJIJIIJI(C1081400e8d.LIZ(this));
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final C1085200eEl LJIJJLI() {
        return new C1085200eEl(C19UF.LIZIZ(C1081400e8d.LIZ(this)), "default");
    }

    @Override // X.InterfaceC1088310eJm
    public final C1HEQ getIcon() {
        return new C1HEQ("default", R.drawable.__res_0x7f0859bb, R.drawable.__res_0x7f0859bb);
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel, X.InterfaceC1088310eJm
    public final C1HEQ LIZLLL() {
        return new C1HEQ("default", R.drawable.__res_0x7f082b87, R.color.__res_0x7f0601ae, R.color.__res_0x7f0601ad);
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final C1HEQ LJIJJ() {
        return new C1HEQ("default", R.drawable.__res_0x7f082b87, R.color.__res_0x7f06028a, R.color.__res_0x7f060289);
    }

    @Override // X.AbstractC1069140dor
    public final boolean LJI() {
        boolean z;
        Bundle extras;
        String string;
        InterfaceC1082590eAY interfaceC1082590eAY = this.k;
        List<? extends InterfaceC1082590eAY> list = w;
        if (!C1085280eEt.LIZ(list, interfaceC1082590eAY)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("canShow >>> false checkSupport = ");
            sb.append(C1085280eEt.LIZ(list, interfaceC1082590eAY));
            sb.append(", sceneType = ");
            sb.append(this.k);
            C19UF.LIZ(StringBuilderCache.release(sb));
            return false;
        }
        SharePackage sharePackageLJJ = LJJ();
        String str = "";
        if (sharePackageLJJ != null && (extras = sharePackageLJJ.getExtras()) != null && (string = extras.getString(ExtraKey.enterFrom.getValue(), "")) != null) {
            str = string;
        }
        if (!Intrinsics.areEqual("personal_homepage", str)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("canShow >>> false, enterFrom == ");
            sb2.append(str);
            sb2.append("  Non-personal_homepage scene");
            C19UF.LIZ(StringBuilderCache.release(sb2));
            return false;
        }
        Aweme aweme = C1081400e8d.LIZ(this);
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Video video = aweme.getVideo();
        if (video == null || video.getDuration() <= 60000) {
            return false;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("canShow >>> ");
        if (C21629519e6.LJJJJLL(C1081400e8d.LIZ(this)) && C21629519e6.LJJLIIJ(C1081400e8d.LIZ(this))) {
            z = true;
        } else {
            z = false;
        }
        sb3.append(z);
        sb3.append(" , AwemeUtils.isSelfAweme(aweme) = ");
        sb3.append(C21629519e6.LJJJJLL(C1081400e8d.LIZ(this)));
        sb3.append(",AwemeUtils.isVideo(aweme) = ");
        sb3.append(C21629519e6.LJJLIIJ(C1081400e8d.LIZ(this)));
        C19UF.LIZ(StringBuilderCache.release(sb3));
        if (!C21629519e6.LJJJJLL(C1081400e8d.LIZ(this)) || !C21629519e6.LJJLIIJ(C1081400e8d.LIZ(this))) {
            return false;
        }
        return true;
    }
}
