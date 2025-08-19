package com.ss.android.ugc.aweme.following.special;

import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.Map;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes33.dex */
public interface ISpecialFollowService {
    void LIZ(String str, String str2, String str3, String str4);

    void LIZIZ(FragmentManager fragmentManager, String str, User user);

    void LIZJ(String str, String str2, int i, String str3, String str4, Map<String, String> map, FragmentManager fragmentManager, LifecycleOwner lifecycleOwner, int i2, Function1<? super Result<SpecialFollowCommitResponse>, Unit> function1);

    void LIZLLL(String str);
}
