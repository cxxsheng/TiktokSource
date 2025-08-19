package com.ss.android.ugc.aweme.emoji.lastedemoji;

import X.C16ER;
import X.C1740380vHV;
import X.C1742410vKm;
import X.C967770bBM;
import X.InterfaceC1238860iEb;
import X.InterfaceC1754250vds;
import Y.ACallableS421S0100000_34;
import android.content.Context;
import bolts.Task;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.emoji.base.BaseEmoji;
import com.ss.android.ugc.aweme.emoji.experiment.ImAnimateDiskClearOpt;
import com.ss.android.ugc.aweme.emoji.experiment.ImAnimateEmojiDiskOpt;
import com.ss.android.ugc.aweme.emoji.service.ISmallEmojiService;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.io.File;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class SmallEmojiServiceImpl implements ISmallEmojiService {
    public static String LIZ;
    public static LinkedList<String> LJFF;
    public static final SmallEmojiServiceImpl INSTANCE = new SmallEmojiServiceImpl();
    public static final Gson LIZIZ = new Gson();
    public static final Type LIZJ = new TypeToken<LinkedList<String>>() { // from class: X.0vKn
    }.getType();
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS332S0000000_34.get$arr$(71));
    public static final AtomicBoolean LJ = new AtomicBoolean(false);

    @Override // com.ss.android.ugc.aweme.emoji.service.ISmallEmojiService
    public final List<String> LJFF() {
        return LIZJ(8);
    }

    @Override // com.ss.android.ugc.aweme.emoji.service.ISmallEmojiService
    public final List<String> LIZ() {
        INSTANCE.getClass();
        return (List) LIZLLL.getValue();
    }

    public static InterfaceC1238860iEb LJII() {
        InterfaceC1754250vds legacy = PlatformAbility.LIZIZ.getLegacy();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mini_emoji_panel_list_string");
        String str = LIZ;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mUserId");
            str = null;
        }
        sb.append(str);
        return legacy.LJJJJLL(StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.emoji.service.ISmallEmojiService
    public final void LIZLLL() {
        AtomicBoolean atomicBoolean = LJ;
        if (!atomicBoolean.get()) {
            return;
        }
        InterfaceC1238860iEb interfaceC1238860iEbLJII = LJII();
        String json = GsonProtectorUtils.toJson(LIZIZ, LJI(), LIZJ);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        ((C16ER) interfaceC1238860iEbLJII).LJIILLIIL(json);
        atomicBoolean.set(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.LinkedList LJI() {
        /*
            java.util.LinkedList<java.lang.String> r0 = com.ss.android.ugc.aweme.emoji.lastedemoji.SmallEmojiServiceImpl.LJFF
            if (r0 == 0) goto L18
            java.lang.String r1 = com.ss.android.ugc.aweme.emoji.lastedemoji.SmallEmojiServiceImpl.LIZ
            if (r1 == 0) goto L18
            com.im.platform.PlatformAbility r0 = com.im.platform.PlatformAbility.LIZIZ
            X.0vPb r0 = r0.getAccount()
            java.lang.String r0 = r0.getCurUserId()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L64
        L18:
            com.im.platform.PlatformAbility r0 = com.im.platform.PlatformAbility.LIZIZ
            X.0vPb r0 = r0.getAccount()
            java.lang.String r0 = r0.getCurUserId()
            com.ss.android.ugc.aweme.emoji.lastedemoji.SmallEmojiServiceImpl.LIZ = r0
            X.0iEb r0 = LJII()
            X.16ER r0 = (X.C16ER) r0
            java.lang.Object r2 = r0.LJIILIIL()
            java.lang.String r2 = (java.lang.String) r2
            if (r2 == 0) goto L3a
            int r0 = r2.length()     // Catch: java.lang.Exception -> L51
            if (r0 == 0) goto L3a
            r0 = 0
            goto L3b
        L3a:
            r0 = 1
        L3b:
            if (r0 == 0) goto L43
            java.util.LinkedList r0 = new java.util.LinkedList     // Catch: java.lang.Exception -> L51
            r0.<init>()     // Catch: java.lang.Exception -> L51
            goto L62
        L43:
            com.google.gson.Gson r1 = com.ss.android.ugc.aweme.emoji.lastedemoji.SmallEmojiServiceImpl.LIZIZ     // Catch: java.lang.Exception -> L51
            java.lang.reflect.Type r0 = com.ss.android.ugc.aweme.emoji.lastedemoji.SmallEmojiServiceImpl.LIZJ     // Catch: java.lang.Exception -> L51
            java.lang.Object r0 = r1.fromJson(r2, r0)     // Catch: java.lang.Exception -> L51
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)     // Catch: java.lang.Exception -> L51
            java.util.LinkedList r0 = (java.util.LinkedList) r0     // Catch: java.lang.Exception -> L51
            goto L62
        L51:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.em.las1.sma56"
            java.lang.String r0 = "ind"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.util.LinkedList r0 = new java.util.LinkedList
            r0.<init>()
        L62:
            com.ss.android.ugc.aweme.emoji.lastedemoji.SmallEmojiServiceImpl.LJFF = r0
        L64:
            java.util.LinkedList<java.lang.String> r0 = com.ss.android.ugc.aweme.emoji.lastedemoji.SmallEmojiServiceImpl.LJFF
            if (r0 != 0) goto L6e
            java.lang.String r0 = "mCurrentUserData"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = 0
        L6e:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.emoji.lastedemoji.SmallEmojiServiceImpl.LJI():java.util.LinkedList");
    }

    @Override // com.ss.android.ugc.aweme.emoji.service.ISmallEmojiService
    public final void LJ(C967770bBM resource) {
        Intrinsics.checkNotNullParameter(resource, "resource");
        C1742410vKm.LIZ = resource;
        if (ImAnimateEmojiDiskOpt.LIZ()) {
            if (((Boolean) ImAnimateDiskClearOpt.LIZ.getValue()).booleanValue() && ImAnimateEmojiDiskOpt.LIZ() && !C1742410vKm.LJ) {
                C1742410vKm.LJ = true;
                Task.callInBackground(new Callable() { // from class: X.0vKg
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        File file = new File(C1742410vKm.LIZ());
                        if (file.exists()) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("清理动态小表情旧资源,path ");
                            sb.append(file);
                            IMLog.i(StringBuilderCache.release(sb));
                            C0HQ8.LJI(file);
                        }
                        return Unit.INSTANCE;
                    }
                });
                return;
            }
            return;
        }
        Task.callInBackground(new ACallableS421S0100000_34(resource, 57));
    }

    @Override // com.ss.android.ugc.aweme.emoji.service.ISmallEmojiService
    public void addEmojiUsage(String emojiText) {
        Intrinsics.checkNotNullParameter(emojiText, "emojiText");
        LJ.set(true);
        if (LJI().contains(emojiText)) {
            LJI().remove(emojiText);
            LJI().addFirst(emojiText);
        } else {
            LJI().addFirst(emojiText);
            if (LJI().size() <= 8) {
                return;
            }
            LJI().removeLast();
        }
    }

    @Override // com.ss.android.ugc.aweme.emoji.service.ISmallEmojiService
    public final List<String> LIZJ(int i) {
        if (!PlatformAbility.LIZIZ.getAccount().isLogin()) {
            return (List) LIZLLL.getValue();
        }
        if (LJI().size() >= i) {
            return CollectionsKt___CollectionsKt.take(LJI(), i);
        }
        ArrayList arrayList = new ArrayList(LJI());
        int i2 = 0;
        while (arrayList.size() < i && i2 < i) {
            Lazy lazy = LIZLLL;
            if (i2 >= ((List) lazy.getValue()).size()) {
                break;
            }
            Object obj = ((List) lazy.getValue()).get(i2);
            if (arrayList.contains(obj)) {
                i2++;
            } else {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.emoji.service.ISmallEmojiService
    public final List<BaseEmoji> LIZIZ(Context context, List<String> list, Integer num) {
        int iIntValue;
        C1740380vHV c1740380vHV = new C1740380vHV(context);
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 8;
        }
        List<BaseEmoji> listLIZ = c1740380vHV.LIZ(iIntValue, list);
        Intrinsics.checkNotNullExpressionValue(listLIZ, "convertEmojiTextsToEmojis(...)");
        return listLIZ;
    }
}
