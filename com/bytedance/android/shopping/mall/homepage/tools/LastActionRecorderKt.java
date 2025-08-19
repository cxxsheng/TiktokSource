package com.bytedance.android.shopping.mall.homepage.tools;

import X.C0N1X;
import com.bytedance.android.ec.hybrid.list.ability.AbilityManager;
import com.bytedance.android.shopping.mall.homepage.card.live.LiveCardData;
import com.bytedance.android.shopping.mall.homepage.card.live.NativeLiveCard;
import com.bytedance.android.shopping.mall.homepage.card.video.NativeVideoCard;
import com.bytedance.android.shopping.mall.homepage.card.video.VideoCardData;
import com.bytedance.forest.utils.LoaderUtils;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS181S1100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes7.dex */
public final class LastActionRecorderKt {
    public static final void LIZIZ(NativeVideoCard nativeVideoCard, boolean z, Function1<? super String, Unit> function1) {
        String itemId;
        C0N1X c0n1x;
        VideoCardData.Video video;
        Intrinsics.checkNotNullParameter(nativeVideoCard, "<this>");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("1_4_");
        VideoCardData videoCardData = nativeVideoCard.W;
        if (videoCardData == null || (video = videoCardData.getVideo()) == null || (itemId = video.getItemId()) == null) {
            itemId = "";
        }
        sb.append(itemId);
        String strRelease = StringBuilderCache.release(sb);
        AbilityManager abilityManager = nativeVideoCard.getAbilityManager();
        if (abilityManager != null && (c0n1x = (C0N1X) abilityManager.getAbility(C0N1X.class)) != null) {
            c0n1x.LIZ(strRelease, new ALambdaS181S1100000_4((Function1) function1, (Function1<? super String, Unit>) strRelease, (String) 13), z);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v16, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v5, types: [T, java.lang.String] */
    public static final void LIZ(NativeLiveCard nativeLiveCard, boolean z, final Function1 function1) {
        String roomId;
        String uid;
        C0N1X c0n1x;
        LiveCardData.Live live;
        String uid2;
        LiveCardData.Live live2;
        LiveCardData.Live live3;
        Intrinsics.checkNotNullParameter(nativeLiveCard, "<this>");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("1_1_");
        LiveCardData liveCardData = nativeLiveCard.y;
        String str = "";
        if (liveCardData == null || (live3 = liveCardData.getLive()) == null || (roomId = live3.getRoomId()) == null) {
            roomId = "";
        }
        sb.append(roomId);
        objectRef.element = StringBuilderCache.release(sb);
        LoaderUtils loaderUtils = LoaderUtils.INSTANCE;
        LiveCardData liveCardData2 = nativeLiveCard.y;
        if (liveCardData2 != null && (live2 = liveCardData2.getLive()) != null) {
            uid = live2.getUid();
        } else {
            uid = null;
        }
        if (loaderUtils.isNotNullOrEmpty(uid)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append((String) objectRef.element);
            sb2.append('_');
            LiveCardData liveCardData3 = nativeLiveCard.y;
            if (liveCardData3 != null && (live = liveCardData3.getLive()) != null && (uid2 = live.getUid()) != null) {
                str = uid2;
            }
            sb2.append(str);
            objectRef.element = StringBuilderCache.release(sb2);
        }
        AbilityManager abilityManager = nativeLiveCard.getAbilityManager();
        if (abilityManager != null && (c0n1x = (C0N1X) abilityManager.getAbility(C0N1X.class)) != null) {
            c0n1x.LIZ((String) objectRef.element, new Function0<Unit>() { // from class: com.bytedance.android.shopping.mall.homepage.tools.LastActionRecorderKt$recordClickLastAction$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    Function1<String, Unit> function12 = function1;
                    if (function12 != null) {
                        function12.invoke(objectRef.element);
                    }
                    return Unit.INSTANCE;
                }
            }, z);
        }
    }
}
