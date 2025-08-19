package com.ss.android.ugc.aweme.album.api;

import X.C0QLQ;
import X.InterfaceC672930QKy;
import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.als.dsl.AlsComponentBuilder;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.album.MvChoosePhotoScene;
import com.ss.android.ugc.aweme.album.model.ChooseMediaViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes9.dex */
public interface IAlbumComponentFactory {
    boolean LIZ(ObjectContainer objectContainer);

    void LIZIZ(int i, AlsComponentBuilder alsComponentBuilder, MvChoosePhotoScene mvChoosePhotoScene);

    C0QLQ LIZJ(FragmentActivity fragmentActivity, ObjectContainer objectContainer, int i, int i2, long j, long j2, Function1<? super Integer, Unit> function1, ObjectContainer objectContainer2, ChooseMediaViewModel chooseMediaViewModel);

    InterfaceC672930QKy LIZLLL(Activity activity);
}
