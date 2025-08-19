package com.ss.android.ugc.aweme.commercialize;

import X.AbstractViewOnClickListenerC2164708Ti;
import X.AnonymousClass1087;
import android.content.Context;
import android.view.View;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.JvmStatic;

/* loaded from: classes33.dex */
public interface IAvatarDecorationViewService {
    public static final AnonymousClass1087 LIZ = AnonymousClass1087.LIZ;

    void LIZ();

    void LIZIZ();

    void LIZJ(User user, Context context, AbstractViewOnClickListenerC2164708Ti abstractViewOnClickListenerC2164708Ti);

    void LIZLLL(User user, String str, String str2);

    void LJ(View view, boolean z);

    void LJFF(String str, String str2, String str3);

    void LJI();

    void LJII();

    String LJIIIIZZ(User user);

    /* renamed from: com.ss.android.ugc.aweme.commercialize.IAvatarDecorationViewService$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        static {
            AnonymousClass1087 anonymousClass1087 = IAvatarDecorationViewService.LIZ;
        }

        @JvmStatic
        public static String getWithDecoration(User user) {
            IAvatarDecorationViewService.LIZ.getClass();
            if (AnonymousClass1087.LIZIZ(user)) {
                return ProfileManager.VERSION;
            }
            return "0";
        }
    }
}
