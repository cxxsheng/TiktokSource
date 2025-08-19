package com.ss.android.ugc.aweme.account.business.network.transformer;

import X.C0V19;
import X.C0V1C;
import X.C0V4L;
import X.C0V5I;
import X.C0VIV;
import X.C793650Uy0;
import X.C794220Uyv;
import X.C794740Uzl;
import X.C800460VLl;
import X.InterfaceC799770VIu;
import android.os.Bundle;
import androidx.lifecycle.LifecycleOwnerKt;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.experiment.RestRelatedRequestUseSaaSOpt;
import com.ss.android.ugc.aweme.account.business.onekey.OneKeyForceBindFragment;
import com.ss.android.ugc.aweme.account.utils.AccountMobHelper;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.user.network.UserApi;
import io.reactivex.MaybeEmitter;
import io.reactivex.MaybeOnSubscribe;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes13.dex */
public final class OneKeyForceBindTransformer implements MaybeOnSubscribe<C0V19<C794220Uyv>> {
    public final BaseAccountFlowFragment LIZ;
    public final String LIZIZ;

    public final HashMap<String, String> LIZ() {
        boolean z;
        String string;
        String string2;
        HashMap<String, String> map = new HashMap<>();
        map.put("bind_type", "oneclick_bind");
        map.put("mobile_type", LiveAudienceAvatarConfig.DEFAULT);
        map.put("bind_channel", "bind_oneclickbind");
        map.put("uid_type", AccountMobHelper.LIZLLL());
        Bundle arguments = this.LIZ.getArguments();
        if (arguments != null && arguments.containsKey("creds_guide_type")) {
            z = true;
        } else {
            z = false;
        }
        String str = "";
        if (z) {
            Bundle arguments2 = this.LIZ.getArguments();
            if (arguments2 == null || (string2 = arguments2.getString("creds_guide_type")) == null) {
                string2 = "";
            }
            map.put("creds_guide_type", string2);
        }
        Bundle arguments3 = this.LIZ.getArguments();
        if (arguments3 != null && arguments3.containsKey("creds_guide_task_id")) {
            Bundle arguments4 = this.LIZ.getArguments();
            if (arguments4 != null && (string = arguments4.getString("creds_guide_task_id")) != null) {
                str = string;
            }
            map.put("creds_guide_task_id", str);
        }
        return map;
    }

    public final void LIZIZ(HashMap<String, String> map) {
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        this.LIZ.appendCommonParams(c793650Uy0, LIZ());
        C0V5I.LIZIZ(this.LIZ, c793650Uy0);
        c793650Uy0.LIZLLL("button", "next");
        c793650Uy0.LJ(map);
        Map<String, String> map2 = c793650Uy0.LIZ;
        Intrinsics.checkNotNullExpressionValue(map2, "builder(...)");
        C0V4L.LIZJ(AccountMobHelper.LIZLLL(), map2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [com.ss.android.ugc.aweme.account.business.network.transformer.OneKeyForceBindTransformer$subscribe$1] */
    @Override // io.reactivex.MaybeOnSubscribe
    public final void subscribe(MaybeEmitter<C0V19<C794220Uyv>> emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        InterfaceC799770VIu interfaceC799770VIuLJIIJJI = C800460VLl.LJIIJJI();
        this.LIZ.getContext();
        final C794740Uzl c794740Uzl = new C794740Uzl(this, emitter, this.LIZIZ);
        c794740Uzl.LIZ = UserApi.LIZ();
        if (RestRelatedRequestUseSaaSOpt.LIZIZ()) {
            c794740Uzl = new C0VIV() { // from class: com.ss.android.ugc.aweme.account.business.network.transformer.OneKeyForceBindTransformer.subscribe.1
                @Override // X.C0VIV
                public final void LJ(C0V1C c0v1c) {
                    c794740Uzl.LJ(c0v1c);
                }

                @Override // X.C0VIV
                public final void LIZ(Bundle bundle) {
                    String string;
                    String string2;
                    String string3 = null;
                    if (bundle != null) {
                        string = bundle.getString("access_token");
                        string2 = bundle.getString("carrier_from");
                        string3 = bundle.getString("carrier_app_id");
                    } else {
                        string = null;
                        string2 = null;
                    }
                    BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(OneKeyForceBindTransformer.this.LIZ), null, null, new OneKeyForceBindTransformer$subscribe$1$onSuccess$1(string, string2, OneKeyForceBindTransformer.this, string3, c794740Uzl, null), 3, null);
                }
            };
        }
        interfaceC799770VIuLJIIJJI.LJ(c794740Uzl);
    }

    public OneKeyForceBindTransformer(OneKeyForceBindFragment fragment, String profileKey) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(profileKey, "profileKey");
        this.LIZ = fragment;
        this.LIZIZ = profileKey;
    }
}
