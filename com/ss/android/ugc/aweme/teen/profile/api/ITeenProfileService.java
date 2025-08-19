package com.ss.android.ugc.aweme.teen.profile.api;

import X.InterfaceC1304910jx8;
import Y.AConsumerS99S0100000_12;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.HashMap;

/* loaded from: classes22.dex */
public interface ITeenProfileService {
    Class<? extends TeenAmeBaseFragment> LIZ();

    boolean LIZIZ(Boolean bool);

    void LIZJ();

    boolean LIZLLL();

    Disposable LJ(String str, String str2, boolean z, HashMap map, AConsumerS99S0100000_12 aConsumerS99S0100000_12, AConsumerS99S0100000_12 aConsumerS99S0100000_122);

    void LJFF(int i, Aweme aweme, User user, String str, Fragment fragment, String str2);

    void LJI(InterfaceC1304910jx8 interfaceC1304910jx8);

    void LJII(InterfaceC1304910jx8 interfaceC1304910jx8);

    Class<? extends TeenAmeBaseFragment> LJIIIIZZ();

    Disposable LJIIIZ(Aweme aweme, User user, HashMap<String, String> map, String str, Consumer<BaseResponse> consumer, Consumer<Throwable> consumer2);

    void addNitaView();

    void init();

    void preloadNitaView();
}
