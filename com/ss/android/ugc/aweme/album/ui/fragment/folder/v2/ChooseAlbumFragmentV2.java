package com.ss.android.ugc.aweme.album.ui.fragment.folder.v2;

import X.C507550Joc;
import X.C526040KdL;
import X.C541620L5x;
import X.InterfaceC540200L0l;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.album.ui.fragment.folder.AlbumFolderPage;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class ChooseAlbumFragmentV2 extends AlbumFolderPage {
    public C541620L5x n;
    public final Lazy o = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 221));

    @Override // com.ss.android.ugc.aweme.album.ui.fragment.folder.AlbumFolderPage
    public final void AV() {
    }

    @Override // X.C426210Ggi, X.C426200Ggh, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/album/ui/fragment/folder/v2/ChooseAlbumFragmentV2";
    }

    @Override // X.C426210Ggi, X.C426200Ggh, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "ChooseAlbumFragmentV2";
    }

    @Override // com.ss.android.ugc.aweme.album.ui.fragment.folder.AlbumFolderPage
    public final void uV() {
    }

    @Override // com.ss.android.ugc.aweme.album.ui.fragment.folder.AlbumFolderPage
    public final void xV() {
    }

    @Override // com.ss.android.ugc.aweme.album.ui.fragment.folder.AlbumFolderPage, X.C426200Ggh, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ((C526040KdL) this.o.getValue()).a.observe(this, new C507550Joc(new ALambdaS896S0100000_12(this, 132)));
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0L5z] */
    @Override // com.ss.android.ugc.aweme.album.ui.fragment.folder.AlbumFolderPage
    public final C541620L5x vV(int i, int i2) {
        C541620L5x c541620L5x = this.n;
        if (c541620L5x != null) {
            Intrinsics.checkNotNull(c541620L5x);
            return c541620L5x;
        }
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        C541620L5x c541620L5x2 = new C541620L5x(fragmentActivityRequireActivity, i2, new InterfaceC540200L0l() { // from class: X.0L5z
            @Override // X.InterfaceC540200L0l
            public final void LIZ(C099G c099g, boolean z) {
                if (c099g != null) {
                    this.LIZ.getClass();
                    InterfaceC540200L0l interfaceC540200L0l = this.LIZ.f;
                    if (interfaceC540200L0l != null) {
                        interfaceC540200L0l.LIZ(c099g, true);
                    }
                    ((C526040KdL) this.LIZ.o.getValue()).b.setValue(c099g);
                }
            }
        }, i);
        this.n = c541620L5x2;
        Intrinsics.checkNotNull(c541620L5x2);
        return c541620L5x2;
    }
}
