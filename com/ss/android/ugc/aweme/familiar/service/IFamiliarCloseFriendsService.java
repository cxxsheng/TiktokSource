package com.ss.android.ugc.aweme.familiar.service;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.closefriends.MomentPageEnterParamsBuilder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.lego.LegoTask;
import java.util.Map;
import kotlin.jvm.functions.Function3;

/* loaded from: classes47.dex */
public interface IFamiliarCloseFriendsService {
    String LIZ(Context context, boolean z);

    int LIZIZ();

    void LIZJ(Context context, Bundle bundle, boolean z);

    Map<String, Long> LIZLLL();

    LegoTask LJ();

    void LJFF(Context context, MomentPageEnterParamsBuilder momentPageEnterParamsBuilder, Integer num, Bundle bundle);

    String LJI(Aweme aweme);

    boolean LJII(Aweme aweme);

    boolean LJIIIIZZ(Context context);

    Aweme LJIIIZ();

    boolean LJIIJ();

    Aweme LJIIJJI();

    void LJIIL(Fragment fragment);

    void LJIILIIL(Fragment fragment, Function3 function3);

    boolean LJIILJJIL();

    boolean LJIILL(Bundle bundle, Aweme aweme);

    void LJIILLIIL(Context context);

    boolean LJIIZILJ();

    /* loaded from: classes24.dex */
    public static final class DefaultImpls {
        public static /* synthetic */ void enterMomentPage$default(IFamiliarCloseFriendsService iFamiliarCloseFriendsService, Context context, MomentPageEnterParamsBuilder momentPageEnterParamsBuilder, Integer num, Bundle bundle, int i, Object obj) {
            if (obj == null) {
                if ((i & 4) != 0) {
                    num = null;
                }
                if ((i & 8) != 0) {
                    bundle = null;
                }
                iFamiliarCloseFriendsService.LJFF(context, momentPageEnterParamsBuilder, num, bundle);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: enterMomentPage");
        }
    }
}
