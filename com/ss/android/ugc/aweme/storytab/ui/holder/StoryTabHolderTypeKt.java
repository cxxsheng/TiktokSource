package com.ss.android.ugc.aweme.storytab.ui.holder;

import X.C1D04;
import X.C1D0B;
import X.C1D0E;
import X.C1D0F;
import X.C1D0K;
import X.C1D1U;
import android.view.ViewGroup;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.familiar.tab.framework.config.SocialTabConfigBuilder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.UserItem;
import com.ss.android.ugc.aweme.storytab.ui.holder.StoryTabHolderType;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS573S0200000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* loaded from: classes44.dex */
public final class StoryTabHolderTypeKt {
    public static final void LIZ(SocialTabConfigBuilder.SocialTabHolderFactoryRegister socialTabHolderFactoryRegister) {
        Intrinsics.checkNotNullParameter(socialTabHolderFactoryRegister, "<this>");
        C1D1U<UserItem> c1d1u = new C1D1U<UserItem>() { // from class: X.1D1O
            @Override // X.C1D1U
            public final Enum type() {
                return StoryTabHolderType.PRIVIEW;
            }

            @Override // X.C1D1U
            public final String LIZ(UserItem userItem) {
                String aid;
                UserItem data = userItem;
                Intrinsics.checkNotNullParameter(data, "data");
                Aweme awemeLIZ = data.LIZ();
                if (awemeLIZ == null || (aid = awemeLIZ.getAid()) == null) {
                    return "";
                }
                return aid;
            }

            @Override // X.C1D1U
            public final boolean LIZLLL(UserItem userItem, UserItem userItem2) {
                return C2253321D1j.LIZ(this, userItem, userItem2);
            }

            @Override // X.C1D1U
            public final Function0 LIZJ(ViewGroup parent, C2253121D0p socialTabContext) {
                Intrinsics.checkNotNullParameter(socialTabContext, "socialTabContext");
                Intrinsics.checkNotNullParameter(parent, "parent");
                return new ALambdaS573S0200000_48(parent, socialTabContext, 88);
            }

            @Override // X.C1D1U
            public final Integer LIZIZ(C2253121D0p socialTabContext, int i, Object obj) {
                Intrinsics.checkNotNullParameter(socialTabContext, "socialTabContext");
                return null;
            }
        };
        ((ArrayList) socialTabHolderFactoryRegister.LIZ).add(c1d1u);
        socialTabHolderFactoryRegister.LIZIZ.put(UserItem.class, c1d1u.type());
        StoryProfileTabAwemeHolderCreator storyProfileTabAwemeHolderCreator = new StoryProfileTabAwemeHolderCreator(StoryTabHolderType.POST);
        StoryTabHolderTypeKt$createStoryTabHolderFactory$1 storyTabHolderTypeKt$createStoryTabHolderFactory$1 = (StoryTabHolderTypeKt$createStoryTabHolderFactory$1) new Function1<Aweme, Boolean>() { // from class: com.ss.android.ugc.aweme.storytab.ui.holder.StoryTabHolderTypeKt$createStoryTabHolderFactory$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(Aweme aweme) {
                boolean z;
                Aweme aweme2 = aweme;
                Intrinsics.checkNotNullParameter(aweme2, "aweme");
                if (aweme2.getAwemeType() != 2) {
                    z = true;
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            }
        };
        ((ArrayList) socialTabHolderFactoryRegister.LIZ).add(storyProfileTabAwemeHolderCreator);
        LinkedHashMap linkedHashMap = (LinkedHashMap) socialTabHolderFactoryRegister.LIZJ;
        Object arrayList = linkedHashMap.get(Aweme.class);
        if (arrayList == null) {
            arrayList = new ArrayList();
            linkedHashMap.put(Aweme.class, arrayList);
        }
        Enum<?> enumType = storyProfileTabAwemeHolderCreator.type();
        TypeIntrinsics.beforeCheckcastToFunctionOfArity(storyTabHolderTypeKt$createStoryTabHolderFactory$1, 1);
        ((List) arrayList).add(TuplesKt.to(enumType, storyTabHolderTypeKt$createStoryTabHolderFactory$1));
        StoryProfileTabAwemeHolderCreator storyProfileTabAwemeHolderCreator2 = new StoryProfileTabAwemeHolderCreator(StoryTabHolderType.POST_IMAGE);
        StoryTabHolderTypeKt$createStoryTabHolderFactory$2 storyTabHolderTypeKt$createStoryTabHolderFactory$2 = (StoryTabHolderTypeKt$createStoryTabHolderFactory$2) new Function1<Aweme, Boolean>() { // from class: com.ss.android.ugc.aweme.storytab.ui.holder.StoryTabHolderTypeKt$createStoryTabHolderFactory$2
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(Aweme aweme) {
                boolean z;
                Aweme aweme2 = aweme;
                Intrinsics.checkNotNullParameter(aweme2, "aweme");
                if (aweme2.getAwemeType() == 2) {
                    z = true;
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            }
        };
        ((ArrayList) socialTabHolderFactoryRegister.LIZ).add(storyProfileTabAwemeHolderCreator2);
        LinkedHashMap linkedHashMap2 = (LinkedHashMap) socialTabHolderFactoryRegister.LIZJ;
        Object arrayList2 = linkedHashMap2.get(Aweme.class);
        if (arrayList2 == null) {
            arrayList2 = new ArrayList();
            linkedHashMap2.put(Aweme.class, arrayList2);
        }
        Enum<?> enumType2 = storyProfileTabAwemeHolderCreator2.type();
        TypeIntrinsics.beforeCheckcastToFunctionOfArity(storyTabHolderTypeKt$createStoryTabHolderFactory$2, 1);
        ((List) arrayList2).add(TuplesKt.to(enumType2, storyTabHolderTypeKt$createStoryTabHolderFactory$2));
        C1D1U<C1D04> c1d1u2 = new C1D1U<C1D04>() { // from class: X.1D1Q
            @Override // X.C1D1U
            public final Enum type() {
                return StoryTabHolderType.PUBLISH;
            }

            @Override // X.C1D1U
            public final String LIZ(C1D04 c1d04) {
                C1D04 data = c1d04;
                Intrinsics.checkNotNullParameter(data, "data");
                return data.LIZ;
            }

            @Override // X.C1D1U
            public final boolean LIZLLL(C1D04 c1d04, C1D04 c1d042) {
                return C2253321D1j.LIZ(this, c1d04, c1d042);
            }

            @Override // X.C1D1U
            public final Function0 LIZJ(ViewGroup parent, C2253121D0p socialTabContext) {
                Intrinsics.checkNotNullParameter(socialTabContext, "socialTabContext");
                Intrinsics.checkNotNullParameter(parent, "parent");
                return new ALambdaS573S0200000_48(parent, socialTabContext, 89);
            }

            @Override // X.C1D1U
            public final Integer LIZIZ(C2253121D0p socialTabContext, int i, Object obj) {
                Intrinsics.checkNotNullParameter(socialTabContext, "socialTabContext");
                return null;
            }
        };
        ((ArrayList) socialTabHolderFactoryRegister.LIZ).add(c1d1u2);
        socialTabHolderFactoryRegister.LIZIZ.put(C1D04.class, c1d1u2.type());
        C1D1U<C1D0B> c1d1u3 = new C1D1U<C1D0B>() { // from class: X.1D1P
            @Override // X.C1D1U
            public final Enum type() {
                return StoryTabHolderType.SECTION_SPACE;
            }

            @Override // X.C1D1U
            public final String LIZ(C1D0B data) {
                Intrinsics.checkNotNullParameter(data, "data");
                return String.valueOf(data.hashCode());
            }

            @Override // X.C1D1U
            public final boolean LIZLLL(C1D0B c1d0b, C1D0B c1d0b2) {
                return C2253321D1j.LIZ(this, c1d0b, c1d0b2);
            }

            @Override // X.C1D1U
            public final Function0 LIZJ(ViewGroup parent, C2253121D0p socialTabContext) {
                Intrinsics.checkNotNullParameter(socialTabContext, "socialTabContext");
                Intrinsics.checkNotNullParameter(parent, "parent");
                return new ALambdaS573S0200000_48(parent, socialTabContext, 91);
            }

            @Override // X.C1D1U
            public final Integer LIZIZ(C2253121D0p socialTabContext, int i, Object obj) {
                Intrinsics.checkNotNullParameter(socialTabContext, "socialTabContext");
                return null;
            }
        };
        ((ArrayList) socialTabHolderFactoryRegister.LIZ).add(c1d1u3);
        socialTabHolderFactoryRegister.LIZIZ.put(C1D0B.class, c1d1u3.type());
        C1D1U<C1D0F> c1d1u4 = new C1D1U<C1D0F>() { // from class: X.1D1M
            @Override // X.C1D1U
            public final Enum type() {
                return StoryTabHolderType.SECTION_DATE;
            }

            @Override // X.C1D1U
            public final String LIZ(C1D0F c1d0f) {
                C1D0F data = c1d0f;
                Intrinsics.checkNotNullParameter(data, "data");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("section month: ");
                sb.append(data.LJ);
                return StringBuilderCache.release(sb);
            }

            @Override // X.C1D1U
            public final boolean LIZLLL(C1D0F c1d0f, C1D0F c1d0f2) {
                return C2253321D1j.LIZ(this, c1d0f, c1d0f2);
            }

            @Override // X.C1D1U
            public final Function0 LIZJ(ViewGroup parent, C2253121D0p socialTabContext) {
                Intrinsics.checkNotNullParameter(socialTabContext, "socialTabContext");
                Intrinsics.checkNotNullParameter(parent, "parent");
                return new ALambdaS573S0200000_48(parent, socialTabContext, 90);
            }

            @Override // X.C1D1U
            public final Integer LIZIZ(C2253121D0p socialTabContext, int i, Object obj) {
                Intrinsics.checkNotNullParameter(socialTabContext, "socialTabContext");
                return null;
            }
        };
        ((ArrayList) socialTabHolderFactoryRegister.LIZ).add(c1d1u4);
        socialTabHolderFactoryRegister.LIZIZ.put(C1D0F.class, c1d1u4.type());
        C1D1U<C1D0K> c1d1u5 = new C1D1U<C1D0K>() { // from class: X.1D1N
            @Override // X.C1D1U
            public final Enum type() {
                return StoryTabHolderType.SECTION_YEAR_TITLE;
            }

            @Override // X.C1D1U
            public final String LIZ(C1D0K c1d0k) {
                C1D0K data = c1d0k;
                Intrinsics.checkNotNullParameter(data, "data");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("section-year: ");
                sb.append(data.LIZ);
                return StringBuilderCache.release(sb);
            }

            @Override // X.C1D1U
            public final boolean LIZLLL(C1D0K c1d0k, C1D0K c1d0k2) {
                return C2253321D1j.LIZ(this, c1d0k, c1d0k2);
            }

            @Override // X.C1D1U
            public final Function0 LIZJ(ViewGroup parent, C2253121D0p socialTabContext) {
                Intrinsics.checkNotNullParameter(socialTabContext, "socialTabContext");
                Intrinsics.checkNotNullParameter(parent, "parent");
                return new ALambdaS573S0200000_48(parent, socialTabContext, 92);
            }

            @Override // X.C1D1U
            public final Integer LIZIZ(C2253121D0p socialTabContext, int i, Object obj) {
                Intrinsics.checkNotNullParameter(socialTabContext, "socialTabContext");
                return null;
            }
        };
        ((ArrayList) socialTabHolderFactoryRegister.LIZ).add(c1d1u5);
        socialTabHolderFactoryRegister.LIZIZ.put(C1D0K.class, c1d1u5.type());
        C1D1U<C1D0E> c1d1u6 = new C1D1U<C1D0E>() { // from class: X.1D1T
            @Override // X.C1D1U
            public final Enum type() {
                return StoryTabHolderType.STORY_SHOOT;
            }

            @Override // X.C1D1U
            public final String LIZ(C1D0E data) {
                Intrinsics.checkNotNullParameter(data, "data");
                return String.valueOf(data.hashCode());
            }

            @Override // X.C1D1U
            public final boolean LIZLLL(C1D0E c1d0e, C1D0E c1d0e2) {
                return C2253321D1j.LIZ(this, c1d0e, c1d0e2);
            }

            @Override // X.C1D1U
            public final Function0 LIZJ(ViewGroup parent, C2253121D0p socialTabContext) {
                Intrinsics.checkNotNullParameter(socialTabContext, "socialTabContext");
                Intrinsics.checkNotNullParameter(parent, "parent");
                return new ALambdaS573S0200000_48(parent, socialTabContext, 93);
            }

            @Override // X.C1D1U
            public final Integer LIZIZ(C2253121D0p socialTabContext, int i, Object obj) {
                Intrinsics.checkNotNullParameter(socialTabContext, "socialTabContext");
                return null;
            }
        };
        ((ArrayList) socialTabHolderFactoryRegister.LIZ).add(c1d1u6);
        socialTabHolderFactoryRegister.LIZIZ.put(C1D0E.class, c1d1u6.type());
    }
}
