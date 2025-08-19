package com.ss.android.ugc.aweme.album.api.impl;

import X.C0QLQ;
import X.C0QLS;
import X.InterfaceC672930QKy;
import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.als.dsl.AlsComponentBuilder;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.album.MvChoosePhotoScene;
import com.ss.android.ugc.aweme.album.api.IAlbumComponentFactory;
import com.ss.android.ugc.aweme.album.model.ChooseMediaViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class DefaultIAlbumComponentImpl implements IAlbumComponentFactory {
    @Override // com.ss.android.ugc.aweme.album.api.IAlbumComponentFactory
    public final boolean LIZ(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        return false;
    }

    @Override // com.ss.android.ugc.aweme.album.api.IAlbumComponentFactory
    public final void LIZIZ(int i, AlsComponentBuilder builder, MvChoosePhotoScene parentScene) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
    }

    @Override // com.ss.android.ugc.aweme.album.api.IAlbumComponentFactory
    public final InterfaceC672930QKy LIZLLL(Activity activity) {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.album.api.IAlbumComponentFactory
    public final C0QLQ LIZJ(FragmentActivity fragmentActivity, ObjectContainer objectContainer, int i, int i2, long j, long j2, Function1<? super Integer, Unit> function1, ObjectContainer objectContainer2, ChooseMediaViewModel chooseMediaViewModel) {
        return new C0QLS();
    }
}
