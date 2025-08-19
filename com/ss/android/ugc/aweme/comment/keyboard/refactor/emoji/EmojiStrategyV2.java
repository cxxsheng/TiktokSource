package com.ss.android.ugc.aweme.comment.keyboard.refactor.emoji;

import O.O;
import X.C1053000dOp;
import X.C1061290dcC;
import X.C1061310dcE;
import X.C1145520fo3;
import X.InterfaceC1060950dbe;
import android.content.Context;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.comment.keyboard.refactor.emoji.EmojiStrategyV2;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.emoji.interfaces.ISmallEmojiAdapter;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes18.dex */
public final class EmojiStrategyV2 implements InterfaceC1060950dbe {
    public static C1145520fo3 LIZIZ;
    public static ISmallEmojiAdapter LJ;
    public static String LJFF;
    public static Keva LJI;
    public static final EmojiStrategyV2 LIZ = new EmojiStrategyV2();
    public static final C1145520fo3 LIZJ = new C1145520fo3();
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(183));

    @Override // X.InterfaceC1060950dbe
    public final void LIZJ() {
        Task.call(new Callable() { // from class: X.0dcF
            @Override // java.util.concurrent.Callable
            public final Object call() {
                Keva keva = EmojiStrategyV2.LJI;
                if (keva != null) {
                    keva.storeStringArray("recent_emoji", (String[]) EmojiStrategyV2.LIZJ.LIZ.toArray(new String[0]));
                    return null;
                }
                return null;
            }
        }, Task.BACKGROUND_EXECUTOR);
    }

    @Override // X.InterfaceC1060950dbe
    public final C1061310dcE LIZ(String str) {
        int length;
        ArrayList arrayList;
        List listEmptyList;
        LinkedList<String> linkedList;
        String str2;
        if (LIZIZ == null || (str2 = LJFF) == null || !str2.equals(AccountProxyService.userService().getCurUserId())) {
            LJFF = AccountProxyService.userService().getCurUserId();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("recent_emoji");
            sb.append(AccountProxyService.userService().getCurUserId());
            LJI = Keva.getRepo(StringBuilderCache.release(sb));
            LIZIZ = new C1145520fo3();
            Keva keva = LJI;
            String[] stringArray = null;
            if (keva != null && (stringArray = keva.getStringArray("recent_emoji", null)) != null) {
                length = stringArray.length;
            } else {
                length = 0;
            }
            int i = 8 - length;
            if (i > 0) {
                C1145520fo3 c1145520fo3 = LIZIZ;
                C1061310dcE c1061310dcELIZ = C1061290dcC.LIZ.LIZ(null);
                if (!c1061310dcELIZ.LIZIZ) {
                    List<String> listLIZ = EmojiServiceProxy.get().getSmallService().LIZ();
                    arrayList = new ArrayList();
                    for (Object obj : listLIZ) {
                        if (stringArray == null || !ArraysKt___ArraysKt.contains(stringArray, obj)) {
                            arrayList.add(obj);
                        }
                    }
                } else {
                    List<String> list = c1061310dcELIZ.LIZ;
                    arrayList = new ArrayList();
                    for (Object obj2 : list) {
                        if (stringArray == null || !ArraysKt___ArraysKt.contains(stringArray, obj2)) {
                            arrayList.add(obj2);
                        }
                    }
                }
                int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(i, arrayList.size());
                for (int i2 = 0; i2 < iCoerceAtMost; i2++) {
                    if (c1145520fo3 != null) {
                        c1145520fo3.LIZ((String) arrayList.get((iCoerceAtMost - 1) - i2));
                    }
                }
            }
            if (stringArray != null) {
                for (String str3 : stringArray) {
                    if (str3 != null) {
                        LIZJ.LIZ(str3);
                        C1145520fo3 c1145520fo32 = LIZIZ;
                        if (c1145520fo32 != null) {
                            c1145520fo32.LIZ(str3);
                        }
                    }
                }
            }
        }
        C1145520fo3 c1145520fo33 = LIZIZ;
        if (c1145520fo33 == null || (linkedList = c1145520fo33.LIZ) == null || (listEmptyList = CollectionsKt___CollectionsKt.reversed(linkedList)) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) listEmptyList);
        if (str != null) {
            if (mutableList.contains(str)) {
                mutableList.remove(str);
                mutableList.add(0, str);
            } else {
                mutableList.remove(mutableList.size() - 1);
                mutableList.add(0, str);
            }
        }
        return new C1061310dcE(mutableList, true);
    }

    @Override // X.InterfaceC1060950dbe
    public final void LIZIZ(Context context, Comment comment) {
        if (comment == null || context == null) {
            return;
        }
        try {
            Pattern pattern = (Pattern) LIZLLL.getValue();
            String text = comment.getText();
            if (text == null) {
                text = "";
            }
            Matcher matcher = pattern.matcher(text);
            while (matcher.find()) {
                String strGroup = matcher.group();
                if (LJ == null) {
                    LJ = EmojiServiceProxy.get().getSmartAdapter();
                }
                ISmallEmojiAdapter iSmallEmojiAdapter = LJ;
                if (iSmallEmojiAdapter != null && iSmallEmojiAdapter.isValidEmojiText(strGroup) && strGroup != null) {
                    LIZJ.LIZ(strGroup);
                    C1145520fo3 c1145520fo3 = LIZIZ;
                    if (c1145520fo3 != null) {
                        c1145520fo3.LIZ(strGroup);
                    }
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.ke.re.em.emo23", "uem", "java/lang/Exception", ProfileManager.VERSION);
            C1053000dOp.LJFF(O.C("EmojiStrategyV2 updateEmojiError， message:", e.getMessage()));
        }
    }
}
