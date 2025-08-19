package com.ss.android.ugc.aweme.closefriends.service;

import X.InterfaceC1658650t9g;
import X.InterfaceC972670bJG;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.closefriends.api.model.MomentTabState;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.service.share.callback.SimpleImShareCallback;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes49.dex */
public interface ICloseFriendsFeedBaseService {

    /* loaded from: classes24.dex */
    public static final class DefaultImpls {
    }

    boolean LIZIZ(Aweme aweme);

    void LJ();

    Object LJFF(int i, int i2, int i3, Aweme aweme, String str);

    void LJI(FragmentActivity fragmentActivity, Aweme aweme, SimpleImShareCallback simpleImShareCallback, Map<String, String> map, Bundle bundle);

    void LJII(Activity activity, Aweme aweme, String str);

    boolean LJIIIIZZ(Aweme aweme);

    Object LJIIIZ();

    InterfaceC972670bJG LJIIJ();

    void LJIIJJI(Context context, LifecycleOwner lifecycleOwner, Function0<Bundle> function0, Function0<? extends Function1<? super Boolean, ? extends DialogFragment>> function02, Function0<? extends Function1<? super MomentTabState, Unit>> function03);

    boolean LJIIL(Aweme aweme);

    InterfaceC1658650t9g LJIILIIL();

    boolean LJIILJJIL(Aweme aweme);

    Aweme LJIILL(Aweme aweme);

    boolean LJIILLIIL(Aweme aweme);
}
