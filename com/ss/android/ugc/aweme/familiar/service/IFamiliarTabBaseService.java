package com.ss.android.ugc.aweme.familiar.service;

import X.C1BXO;
import android.app.Activity;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import kotlin.Deprecated;

/* loaded from: classes42.dex */
public interface IFamiliarTabBaseService {
    boolean LLIIL(Activity activity);

    boolean LLIILII(Fragment fragment);

    boolean LLIILZL();

    Class<? extends C1BXO> LLIIZ();

    boolean LLIL();

    boolean LLILII();

    void LLILIL(LifecycleOwner lifecycleOwner, Observer<String> observer);

    boolean LLILL();

    void LLILLIZIL(C1BXO c1bxo);

    boolean LLILLJJLI();

    Class<? extends C1BXO> LLILLL();

    boolean LLILZ(Fragment fragment);

    boolean LLILZIL();

    @Deprecated(message = "不要用这个api")
    int LLILZLL();

    boolean LLIZ(Activity activity);

    void LLIZLLLIL(String str, String str2, Boolean bool, boolean z);

    boolean LLJ();

    boolean LLJI(Activity activity);

    boolean haveFamiliarTab();
}
