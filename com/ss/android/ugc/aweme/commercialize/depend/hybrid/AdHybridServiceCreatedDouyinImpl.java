package com.ss.android.ugc.aweme.commercialize.depend.hybrid;

import X.C1553910qQk;
import X.InterfaceC1545530qDE;
import X.InterfaceC1553860qQf;
import android.net.Uri;
import android.os.Bundle;
import com.ss.android.ugc.aweme.ad.hybrid.api.IAdHybridServiceCreated;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes26.dex */
public final class AdHybridServiceCreatedDouyinImpl implements IAdHybridServiceCreated {
    public static AdHybridServiceCreatedDouyinImpl LIZJ() {
        return new AdHybridServiceCreatedDouyinImpl();
    }

    @Override // com.ss.android.ugc.aweme.ad.hybrid.api.IAdHybridServiceCreated
    public final List<InterfaceC1553860qQf> LIZ() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new InterfaceC1553860qQf() { // from class: X.0qQe
            @Override // X.InterfaceC1553860qQf
            public final void LIZ(Bundle bundle) {
                Intrinsics.checkNotNullParameter(bundle, "bundle");
                int i = bundle.getInt("bundle_app_ad_from");
                String string = bundle.getString("bundle_open_url");
                String strReplace$default = null;
                if (string != null && StringsKt__StringsKt.contains$default((CharSequence) string, (CharSequence) "__back_url__", false, 2, (Object) null)) {
                    Uri.Builder builderBuildUpon = Uri.parse(InterfaceC1553840qQd.LIZ).buildUpon();
                    if (i == 5) {
                        builderBuildUpon.appendQueryParameter("tag", "result_ad");
                    }
                    if (string != null) {
                        String string2 = builderBuildUpon.toString();
                        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                        strReplace$default = StringsKt__StringsJVMKt.replace$default(string, "__back_url__", string2, false, 4, (Object) null);
                    }
                    bundle.putString("bundle_open_url", strReplace$default);
                }
            }
        });
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.ad.hybrid.api.IAdHybridServiceCreated
    public final List<Pair<Class<?>, InterfaceC1545530qDE<?>>> LIZIZ() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new Pair(Aweme.class, new InterfaceC1545530qDE<Aweme>() { // from class: X.0qQj
            @Override // X.InterfaceC1545530qDE
            public final Bundle LIZ(Aweme aweme) {
                Bundle bundle;
                Aweme aweme2 = aweme;
                Intrinsics.checkNotNullParameter(aweme2, "aweme");
                AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme2);
                if (awemeRawAdLIZIZ != null) {
                    bundle = C1553910qQk.LIZIZ(awemeRawAdLIZIZ);
                } else {
                    bundle = new Bundle();
                }
                bundle.putString("aweme_id", aweme2.getAid());
                bundle.putString("owner_id", aweme2.getAuthorUid());
                bundle.putBoolean("bundle_is_from_app_ad", AwemeRawAdExtensions.LJII(aweme2));
                bundle.putBoolean("bundle_forbidden_jump", true);
                return bundle;
            }
        }));
        arrayList.add(new Pair(AwemeRawAd.class, new C1553910qQk()));
        return arrayList;
    }
}
