package com.ss.android.ugc.aweme.familiar.tab.framework;

import X.C1103490eiG;
import X.C1D10;
import X.C1D11;
import X.C1D17;
import X.C1D1F;
import X.C1D1G;
import X.C1D1U;
import X.C1D1X;
import X.C2253121D0p;
import X.C2253201D0x;
import X.C2253211D0y;
import X.C2253221D0z;
import X.C967970bBg;
import X.InterfaceC1103520eiJ;
import X.InterfaceC2252981D0b;
import X.InterfaceC2252991D0c;
import X.InterfaceC2253141D0r;
import X.InterfaceC2253161D0t;
import X.InterfaceC2253181D0v;
import X.InterfaceC789210Uqq;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.familiar.tab.framework.common.SocialTabCommonComponent;
import com.ss.android.ugc.aweme.familiar.tab.framework.common.SocialTabHolderType;
import com.ss.android.ugc.aweme.familiar.tab.framework.compat.profile.SocialTabProfileComponentCompat;
import com.ss.android.ugc.aweme.familiar.tab.framework.compat.profile.SocialTabProfileFragment;
import com.ss.android.ugc.aweme.familiar.tab.framework.config.SocialTabConfigBuilder;
import com.ss.android.ugc.aweme.familiar.tab.framework.factory.DefaultSocialTabRepo;
import com.ss.android.ugc.aweme.familiar.tab.framework.factory.DefaultTabLayout;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS573S0200000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class SocialTabFrameworkServiceImp implements ISocialTabFrameworkService {
    public static volatile SocialTabFrameworkServiceImp LIZ;

    public static SocialTabFrameworkServiceImp LJFF() {
        if (LIZ == null) {
            synchronized (SocialTabFrameworkServiceImp.class) {
                if (LIZ == null) {
                    LIZ = new SocialTabFrameworkServiceImp();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.familiar.tab.framework.ISocialTabFrameworkService
    public final Fragment LIZJ(C1D11 config) {
        Intrinsics.checkNotNullParameter(config, "config");
        return C2253211D0y.LIZJ("RecommendUserList", config);
    }

    /* JADX WARN: Type inference failed for: r10v0, types: [X.0Uqp] */
    /* JADX WARN: Type inference failed for: r8v0, types: [X.1D0s] */
    @Override // com.ss.android.ugc.aweme.familiar.tab.framework.ISocialTabFrameworkService
    public final C1D11 LIZIZ(Function1<? super SocialTabConfigBuilder, Unit> builderBlock) {
        Intrinsics.checkNotNullParameter(builderBlock, "builderBlock");
        SocialTabConfigBuilder socialTabConfigBuilder = new SocialTabConfigBuilder();
        builderBlock.invoke(socialTabConfigBuilder);
        User user = socialTabConfigBuilder.LIZ;
        if (user != null) {
            InterfaceC1103520eiJ interfaceC1103520eiJ = socialTabConfigBuilder.LIZIZ;
            if (interfaceC1103520eiJ == null) {
                interfaceC1103520eiJ = new InterfaceC1103520eiJ() { // from class: X.0eiF
                    @Override // X.InterfaceC1103520eiJ
                    public final InterfaceC2252991D0c LIZ(C2253121D0p socialTabContext) {
                        Intrinsics.checkNotNullParameter(socialTabContext, "socialTabContext");
                        return new DefaultSocialTabRepo(socialTabContext, new InterfaceC1103440eiB() { // from class: X.0eiE
                            @Override // X.InterfaceC1103440eiB
                            public final InterfaceC1103430eiA<Object> LIZ(C2253121D0p it) {
                                Intrinsics.checkNotNullParameter(it, "it");
                                return new InterfaceC1103430eiA<Object>() { // from class: X.0eiD
                                    @Override // X.InterfaceC1103430eiA
                                    public final Object LIZIZ() {
                                        return new Object();
                                    }

                                    @Override // X.InterfaceC1103430eiA
                                    public final Object LIZ(Object obj) {
                                        return CollectionsKt__CollectionsKt.emptyList();
                                    }

                                    @Override // X.InterfaceC1103430eiA
                                    public final Object LIZJ(Object obj) {
                                        return Boxing.boxBoolean(true);
                                    }
                                };
                            }
                        });
                    }
                };
            }
            ?? r8 = new InterfaceC2253161D0t(socialTabConfigBuilder.LIZJ) { // from class: X.1D0s
                public final InterfaceC2253161D0t LIZ;

                {
                    this.LIZ = interfaceC2253161D0t;
                }

                @Override // X.InterfaceC2253161D0t
                public final List<C1D0Z> LIZ(C2253121D0p socialTabContext) {
                    List<C1D0Z> listEmptyList;
                    Intrinsics.checkNotNullParameter(socialTabContext, "socialTabContext");
                    List<C1D0Z> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) CollectionsKt__CollectionsKt.listOf((Object[]) new C1D0Z[]{new SocialTabCommonComponent(socialTabContext), new SocialTabProfileComponentCompat(socialTabContext)}));
                    InterfaceC2253161D0t interfaceC2253161D0t = this.LIZ;
                    if (interfaceC2253161D0t == null || (listEmptyList = interfaceC2253161D0t.LIZ(socialTabContext)) == null) {
                        listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                    }
                    mutableList.addAll(listEmptyList);
                    return mutableList;
                }
            };
            C1D1F c1d1f = socialTabConfigBuilder.LIZLLL;
            if (c1d1f == null) {
                c1d1f = new C1D1F() { // from class: X.1D1s
                    @Override // X.C1D1F
                    public final C1D1D LIZ(C2253121D0p socialTabContext) {
                        Intrinsics.checkNotNullParameter(socialTabContext, "socialTabContext");
                        return new DefaultTabLayout(socialTabContext);
                    }
                };
            }
            SocialTabConfigBuilder.SocialTabHolderFactoryRegister socialTabHolderFactoryRegister = socialTabConfigBuilder.LJIIIZ;
            ((ArrayList) socialTabHolderFactoryRegister.LIZ).add(new C1D1U<C967970bBg>() { // from class: X.1D1V
                @Override // X.C1D1U
                public final Enum type() {
                    return SocialTabHolderType.HEADER_HOLDER;
                }

                @Override // X.C1D1U
                public final String LIZ(C967970bBg c967970bBg) {
                    C967970bBg data = c967970bBg;
                    Intrinsics.checkNotNullParameter(data, "data");
                    return data.LIZIZ;
                }

                @Override // X.C1D1U
                public final boolean LIZLLL(C967970bBg c967970bBg, C967970bBg c967970bBg2) {
                    return C2253321D1j.LIZ(this, c967970bBg, c967970bBg2);
                }

                @Override // X.C1D1U
                public final Function0 LIZJ(ViewGroup parent, C2253121D0p socialTabContext) {
                    Intrinsics.checkNotNullParameter(socialTabContext, "socialTabContext");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    return new ALambdaS573S0200000_48(parent, socialTabContext, 14);
                }

                @Override // X.C1D1U
                public final Integer LIZIZ(C2253121D0p socialTabContext, int i, Object data) {
                    Intrinsics.checkNotNullParameter(socialTabContext, "socialTabContext");
                    Intrinsics.checkNotNullParameter(data, "data");
                    return Integer.valueOf(i);
                }
            });
            socialTabHolderFactoryRegister.LIZIZ.put(C967970bBg.class, SocialTabHolderType.HEADER_HOLDER);
            ((ArrayList) socialTabHolderFactoryRegister.LIZ).add(new C1D1U<C1D17>() { // from class: X.1D1L
                @Override // X.C1D1U
                public final Enum type() {
                    return SocialTabHolderType.STATUS_HOLDER;
                }

                @Override // X.C1D1U
                public final String LIZ(C1D17 c1d17) {
                    C1D17 data = c1d17;
                    Intrinsics.checkNotNullParameter(data, "data");
                    return String.valueOf(data.LIZ.hashCode());
                }

                @Override // X.C1D1U
                public final boolean LIZLLL(C1D17 c1d17, C1D17 c1d172) {
                    return C2253321D1j.LIZ(this, c1d17, c1d172);
                }

                @Override // X.C1D1U
                public final Function0 LIZJ(ViewGroup parent, C2253121D0p socialTabContext) {
                    Intrinsics.checkNotNullParameter(socialTabContext, "socialTabContext");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    return new ALambdaS573S0200000_48(parent, socialTabContext, 15);
                }

                @Override // X.C1D1U
                public final Integer LIZIZ(C2253121D0p socialTabContext, int i, Object data) {
                    Intrinsics.checkNotNullParameter(socialTabContext, "socialTabContext");
                    Intrinsics.checkNotNullParameter(data, "data");
                    return Integer.valueOf(i);
                }
            });
            socialTabHolderFactoryRegister.LIZIZ.put(C1D17.class, SocialTabHolderType.STATUS_HOLDER);
            ?? r10 = new InterfaceC789210Uqq(socialTabHolderFactoryRegister.LIZ, socialTabHolderFactoryRegister.LIZ()) { // from class: X.0Uqp
                public final Function1<Object, Enum<?>> LIZ;
                public final Map<Enum<?>, C1D1U<?>> LIZIZ;
                public final Enum<?>[] LIZJ;

                @Override // X.InterfaceC789210Uqq
                public final Enum<?>[] types() {
                    return this.LIZJ;
                }

                @Override // X.InterfaceC789210Uqq
                public final <T> C1D1U<T> LIZ(Enum<?> type) {
                    Intrinsics.checkNotNullParameter(type, "type");
                    Object obj = ((LinkedHashMap) this.LIZIZ).get(type);
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.familiar.tab.framework.base.SocialTabHolderItem<T of com.ss.android.ugc.aweme.familiar.tab.framework.factory.SocialTabHolderFactory.getHolderItem>");
                    return (C1D1U) obj;
                }

                @Override // X.InterfaceC789210Uqq
                public final <T> C1D1U<T> LIZIZ(T data) {
                    Intrinsics.checkNotNullParameter(data, "data");
                    return LIZ(this.LIZ.invoke(data));
                }

                /* JADX WARN: Multi-variable type inference failed */
                {
                    Intrinsics.checkNotNullParameter(holderItems, "holderItems");
                    Intrinsics.checkNotNullParameter(dataMapToEnumType, "dataMapToEnumType");
                    this.LIZ = dataMapToEnumType;
                    this.LIZIZ = new LinkedHashMap();
                    for (C1D1U<?> c1d1u : holderItems) {
                        this.LIZIZ.put(c1d1u.type(), c1d1u);
                    }
                    this.LIZJ = (Enum[]) ((LinkedHashMap) this.LIZIZ).keySet().toArray(new Enum[0]);
                }
            };
            InterfaceC2253141D0r interfaceC2253141D0r = socialTabConfigBuilder.LJ;
            if (interfaceC2253141D0r == null) {
                interfaceC2253141D0r = new InterfaceC2253141D0r() { // from class: X.1D0q
                    @Override // X.InterfaceC2253141D0r
                    public final C1D19 LIZIZ(C2253121D0p socialTabContext) {
                        Intrinsics.checkNotNullParameter(socialTabContext, "socialTabContext");
                        return null;
                    }

                    @Override // X.InterfaceC2253141D0r
                    public final List<InterfaceC2253451D1w> LIZ(C2253121D0p socialTabContext) {
                        Intrinsics.checkNotNullParameter(socialTabContext, "socialTabContext");
                        return CollectionsKt__CollectionsKt.emptyList();
                    }
                };
            }
            C1D1G c1d1g = socialTabConfigBuilder.LJFF;
            if (c1d1g == null) {
                c1d1g = new C1D1G() { // from class: X.0Lc6
                    @Override // X.C1D1G
                    public final C1D1E LIZ(C2253121D0p socialTabContext) {
                        Intrinsics.checkNotNullParameter(socialTabContext, "socialTabContext");
                        return new C550740Lc5(socialTabContext);
                    }
                };
            }
            InterfaceC2253181D0v interfaceC2253181D0v = socialTabConfigBuilder.LJI;
            if (interfaceC2253181D0v == null) {
                interfaceC2253181D0v = new InterfaceC2253181D0v() { // from class: X.1D0w
                    @Override // X.InterfaceC2253181D0v
                    public final List<InterfaceC967980bBh> LIZ(C2253121D0p socialTabContext) {
                        Intrinsics.checkNotNullParameter(socialTabContext, "socialTabContext");
                        return CollectionsKt__CollectionsKt.emptyList();
                    }
                };
            }
            C1D10 c1d10 = socialTabConfigBuilder.LJII;
            C2253221D0z c2253221D0z = socialTabConfigBuilder.LJIIIIZZ;
            if (c2253221D0z == null) {
                c2253221D0z = new C2253221D0z(false, false, false);
            }
            return new C1D11(user, interfaceC1103520eiJ, r8, c1d1f, r10, interfaceC2253141D0r, c1d1g, interfaceC2253181D0v, c1d10, c2253221D0z);
        }
        throw new IllegalArgumentException("user must set");
    }

    @Override // com.ss.android.ugc.aweme.familiar.tab.framework.ISocialTabFrameworkService
    public final InterfaceC2252991D0c LIZLLL(C2253121D0p socialTabContext, C1103490eiG apiFactory) {
        Intrinsics.checkNotNullParameter(socialTabContext, "socialTabContext");
        Intrinsics.checkNotNullParameter(apiFactory, "apiFactory");
        return new DefaultSocialTabRepo(socialTabContext, apiFactory);
    }

    @Override // com.ss.android.ugc.aweme.familiar.tab.framework.ISocialTabFrameworkService
    public final <T extends Fragment> T LJ(String key, C1D11 config) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(config, "config");
        SocialTabProfileFragment socialTabProfileFragmentLIZ = C1D1X.LIZ(key, config);
        Intrinsics.checkNotNull(socialTabProfileFragmentLIZ, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.familiar.tab.framework.SocialTabFrameworkServiceImp.createSocialTabFragmentFroProfile");
        return socialTabProfileFragmentLIZ;
    }

    @Override // com.ss.android.ugc.aweme.familiar.tab.framework.ISocialTabFrameworkService
    public final InterfaceC2252981D0b LIZ(Class clazz, Fragment fragment) {
        C2253201D0x c2253201D0x;
        C2253121D0p c2253121D0p;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        if (!(fragment instanceof C2253201D0x) || (c2253201D0x = (C2253201D0x) fragment) == null || (c2253121D0p = c2253201D0x.d) == null) {
            return null;
        }
        Object objInvoke = c2253121D0p.LJI.invoke(clazz);
        if (!(objInvoke instanceof InterfaceC2252981D0b)) {
            return null;
        }
        return (InterfaceC2252981D0b) objInvoke;
    }
}
