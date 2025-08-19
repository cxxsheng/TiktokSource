package com.ss.android.ugc.aweme.feed.cache.loader.store.provider;

import X.C03QN;
import X.C19315810an;
import X.InterfaceC1240210iGm;
import X.InterfaceC1240360iH1;
import X.InterfaceC1240400iH5;
import X.InterfaceC780800UdH;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.profile.model.User;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class FollowDataProvider implements InterfaceC1240400iH5, InterfaceC780800UdH<Aweme>, InterfaceC1240210iGm {
    public final List<InterfaceC1240360iH1> LIZ;
    public final int LIZIZ;
    public final Lazy LIZJ;
    public InterfaceC1240360iH1 LIZLLL;

    @Override // X.InterfaceC1240400iH5
    public final boolean LIZLLL() {
        return false;
    }

    @Override // X.InterfaceC1240400iH5
    public final void LJIILIIL(String str) {
    }

    @Override // X.InterfaceC1240400iH5
    public final String LIZIZ() {
        String strLIZIZ;
        InterfaceC1240360iH1 interfaceC1240360iH1 = this.LIZLLL;
        if (interfaceC1240360iH1 == null || (strLIZIZ = interfaceC1240360iH1.LIZIZ()) == null) {
            return "FollowDataProvider";
        }
        return strLIZIZ;
    }

    @Override // X.InterfaceC1240400iH5
    public final ProviderDataChannel LJIIIZ() {
        ProviderDataChannel providerDataChannelLJIIIZ;
        InterfaceC1240360iH1 interfaceC1240360iH1 = this.LIZLLL;
        if (interfaceC1240360iH1 == null || (providerDataChannelLJIIIZ = interfaceC1240360iH1.LJIIIZ()) == null) {
            return ProviderDataChannel.UNKNOWN;
        }
        return providerDataChannelLJIIIZ;
    }

    public final List<String> LJIILJJIL() {
        String[] stringArray = ((Keva) this.LIZJ.getValue()).getStringArray("ids", null);
        if (stringArray == null) {
            return null;
        }
        return ArraysKt___ArraysKt.toMutableList(stringArray);
    }

    @Override // X.InterfaceC1240400iH5
    public final String LJIIL() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FollowDataProvider pickCache: ");
        sb.append(this.LIZIZ);
        StringBuilderCache.release(sb);
        this.LIZLLL = null;
        List<String> listLJIILJJIL = LJIILJJIL();
        if (listLJIILJJIL == null || listLJIILJJIL.isEmpty()) {
            return null;
        }
        for (InterfaceC1240360iH1 interfaceC1240360iH1 : this.LIZ) {
            List<String> listLJIIJJI = interfaceC1240360iH1.LJIIJJI();
            if (listLJIIJJI != null) {
                for (String str : listLJIIJJI) {
                    if (listLJIILJJIL.remove(str)) {
                        this.LIZLLL = interfaceC1240360iH1;
                        LJIILL(this, null, listLJIILJJIL, 1);
                        return str;
                    }
                }
            }
        }
        return null;
    }

    @Override // X.InterfaceC1240400iH5
    public final FeedItemList LJIIJ(String str) {
        InterfaceC1240360iH1 interfaceC1240360iH1 = this.LIZLLL;
        if (interfaceC1240360iH1 != null) {
            return interfaceC1240360iH1.LJIIJ(str);
        }
        return null;
    }

    @Override // X.InterfaceC1240210iGm
    public final void LJIIIIZZ(final List<String> keepRosters) {
        Intrinsics.checkNotNullParameter(keepRosters, "keepRosters");
        List<String> listLJIILJJIL = LJIILJJIL();
        if (listLJIILJJIL == null) {
            return;
        }
        C03QN.LIZ(listLJIILJJIL, new Function1<String, Boolean>() { // from class: com.ss.android.ugc.aweme.feed.cache.loader.store.provider.FollowDataProvider$clearAll$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(String str) {
                String it = str;
                Intrinsics.checkNotNullParameter(it, "it");
                return Boolean.valueOf(!keepRosters.contains(it));
            }
        });
        LJIILL(this, null, listLJIILJJIL, 1);
    }

    @Override // X.InterfaceC780800UdH
    public final void LJ(Object obj) {
        User author;
        User author2;
        Aweme aweme = (Aweme) obj;
        if (aweme != null) {
            if (this.LIZIZ == 1 && (author2 = aweme.getAuthor()) != null && C19315810an.LIZIZ(author2)) {
                LJIILL(this, aweme.getAid(), null, 2);
            } else {
                if (this.LIZIZ != 2 || (author = aweme.getAuthor()) == null || !C19315810an.LJIIIZ(author)) {
                    return;
                }
                LJIILL(this, aweme.getAid(), null, 2);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FollowDataProvider(List<? extends InterfaceC1240360iH1> providers, int i) {
        Intrinsics.checkNotNullParameter(providers, "providers");
        this.LIZ = providers;
        this.LIZIZ = i;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(837));
    }

    public static void LJIILL(FollowDataProvider followDataProvider, String str, List list, int i) {
        List listLJIILJJIL = list;
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) == 0 && listLJIILJJIL != null) {
            followDataProvider.getClass();
        } else {
            listLJIILJJIL = followDataProvider.LJIILJJIL();
            if (listLJIILJJIL == null) {
                listLJIILJJIL = new ArrayList();
            }
        }
        if (str != null) {
            listLJIILJJIL.add(0, str);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("follow data update: ");
        sb.append(CollectionsKt___CollectionsKt.joinToString$default(listLJIILJJIL, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
        StringBuilderCache.release(sb);
        ((Keva) followDataProvider.LIZJ.getValue()).storeStringArray("ids", (String[]) listLJIILJJIL.toArray(new String[0]));
    }
}
