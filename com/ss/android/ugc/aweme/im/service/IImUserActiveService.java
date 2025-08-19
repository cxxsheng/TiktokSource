package com.ss.android.ugc.aweme.im.service;

import X.C1854450yFU;
import X.C1854490yFY;
import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.view.ActiveStatusViewHolderHolder;
import com.ss.android.ugc.aweme.im.service.relations.IUserActiveViewModel;
import com.ss.android.ugc.aweme.im.service.relations.UserActiveFetchScene;
import kotlin.Pair;

/* loaded from: classes31.dex */
public interface IImUserActiveService {
    C1854490yFY LIZ(Fragment fragment, UserActiveFetchScene userActiveFetchScene);

    ActiveStatusViewHolderHolder LIZIZ(ImageView imageView, UserActiveFetchScene userActiveFetchScene, Fragment fragment);

    IUserActiveViewModel LIZJ(Context context, UserActiveFetchScene userActiveFetchScene);

    ActiveStatusViewHolderHolder LIZLLL(ImageView imageView, UserActiveFetchScene userActiveFetchScene, Fragment fragment, boolean z);

    ActiveStatusViewHolderHolder LJ(ImageView imageView, UserActiveFetchScene userActiveFetchScene, Context context);

    boolean LJFF();

    C1854490yFY LJI(Context context, UserActiveFetchScene userActiveFetchScene);

    ActiveStatusViewHolderHolder LJII(ImageView imageView, UserActiveFetchScene userActiveFetchScene, Context context, boolean z);

    Pair<Boolean, String> LJIIIIZZ(String str);

    Long LJIIIZ(String str);

    C1854450yFU LJIIJ(View view, UserActiveFetchScene userActiveFetchScene, Context context);

    IUserActiveViewModel getUserViewModel(Fragment fragment, UserActiveFetchScene userActiveFetchScene);
}
