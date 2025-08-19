package com.ss.android.ugc.aweme.emoji.smallemoji.utils;

import X.C01Z8;
import X.C1739920vGl;
import X.C1740380vHV;
import X.C1740710vI2;
import X.C1742380vKj;
import X.C1743040vLn;
import X.C1743080vLr;
import X.C1744040vNP;
import X.C1752580vbB;
import X.C1849320y7D;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.utils.ReplaceStrategy;
import com.bytedance.ies.NullValueException;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.common.collect.HashBiMap;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.emoji.R$drawable;
import com.ss.android.ugc.aweme.emoji.base.BaseEmoji;
import com.ss.android.ugc.aweme.emoji.experiment.FixLocalSmallEmojiSetting;
import com.ss.android.ugc.aweme.emoji.experiment.SmallEmojiLoadingSetting;
import com.ss.android.ugc.aweme.emoji.interfaces.ISmallEmojiAdapter;
import com.ss.android.ugc.aweme.emoji.lastedemoji.SmallEmojiServiceImpl;
import com.ss.android.ugc.aweme.emoji.mob.EmojiBusinessMobHelper;
import com.ss.android.ugc.aweme.emoji.model.GifSmallEmojiInfo;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceImpl;
import com.ss.android.ugc.aweme.emoji.smallemoji.online.OnlineSmallEmojiResManager;
import com.ss.android.ugc.aweme.emoji.systememoji.SystemEmojiResManager;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes29.dex */
public final class EmojiResHelper implements ISmallEmojiAdapter {
    public static final Companion Companion = new Companion();
    public static volatile EmojiResHelper LJII;
    public ISmallEmojiAdapter LIZ;
    public int LJFF;
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(297));
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(298));
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(299));
    public final Lazy LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 349));
    public final Lazy LJI = LazyKt__LazyJVMKt.lazy((EmojiResHelper$disableOnline$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.emoji.smallemoji.utils.EmojiResHelper$disableOnline$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            try {
                return C01Z8.LIZIZ.LIZ.getDisableOnlineSmallEmoji();
            } catch (NullValueException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.em.sma3.ut.EmojiResHelper$disableOnline$2", "inv1", "com/bytedance/ies/NullValueException", ProfileManager.VERSION);
                return Boolean.FALSE;
            }
        }
    });

    @JvmStatic
    public static final EmojiResHelper getInstance(Context context) {
        Companion.getClass();
        return Companion.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.emoji.interfaces.ISmallEmojiAdapter
    public final int getAllEmojiCount() {
        return LJI().getAllEmojiCount();
    }

    @Override // com.ss.android.ugc.aweme.emoji.interfaces.ISmallEmojiAdapter
    public final String getEmojiResourceMd5() {
        return LJI().getEmojiResourceMd5();
    }

    public static final class Companion {
        @JvmStatic
        public static EmojiResHelper LIZ() {
            if (EmojiResHelper.LJII == null) {
                synchronized (EmojiResHelper.class) {
                    if (EmojiResHelper.LJII == null) {
                        EmojiResHelper.LJII = new EmojiResHelper();
                    }
                }
            }
            EmojiResHelper emojiResHelper = EmojiResHelper.LJII;
            Intrinsics.checkNotNull(emojiResHelper);
            return emojiResHelper;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @JvmStatic
        public final List<BaseEmoji> loadAilabEmoji(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            String[] strArrV = PlatformAbility.LIZIZ.getAwemeMain().V();
            HashBiMap<String, String> hashBiMapLJJJIL = EmojiServiceImpl.LJJJJI().LJJJIL();
            ArrayList arrayList = new ArrayList();
            for (String str : strArrV) {
                String str2 = hashBiMapLJJJIL.get(str);
                if (str2 != null && !TextUtils.isEmpty(str2)) {
                    arrayList.add(str2);
                }
            }
            int size = arrayList.size();
            List listLIZJ = arrayList;
            if (size < 8) {
                listLIZJ = SmallEmojiServiceImpl.INSTANCE.LIZJ(8);
            }
            List<BaseEmoji> listLIZ = new C1740380vHV(context).LIZ(listLIZJ.size(), listLIZJ);
            Intrinsics.checkNotNullExpressionValue(listLIZ, "convertEmojiTextsToEmojis(...)");
            return listLIZ;
        }
    }

    public final ISmallEmojiAdapter LJI() {
        String str;
        String str2;
        if (!((Boolean) this.LJI.getValue()).booleanValue() && OnlineSmallEmojiResManager.LJIILIIL.LJIIIIZZ()) {
            ISmallEmojiAdapter iSmallEmojiAdapter = this.LIZ;
            if (iSmallEmojiAdapter == null || (iSmallEmojiAdapter instanceof C1744040vNP)) {
                synchronized (this) {
                    this.LIZ = new ISmallEmojiAdapter() { // from class: X.0vKj
                        public static final /* synthetic */ int LIZ = 0;

                        @Override // com.ss.android.ugc.aweme.emoji.interfaces.ISmallEmojiAdapter
                        public final String getEmojiResourceMd5() {
                            OnlineSmallEmojiResManager onlineSmallEmojiResManager = OnlineSmallEmojiResManager.LJIILIIL;
                            return OnlineSmallEmojiResManager.LJIILIIL.LJIIIIZZ;
                        }

                        @Override // com.ss.android.ugc.aweme.emoji.interfaces.ISmallEmojiAdapter
                        public final int getAllEmojiCount() {
                            int size;
                            OnlineSmallEmojiResManager onlineSmallEmojiResManager = OnlineSmallEmojiResManager.LJIILIIL;
                            OnlineSmallEmojiResManager onlineSmallEmojiResManager2 = OnlineSmallEmojiResManager.LJIILIIL;
                            synchronized (onlineSmallEmojiResManager2) {
                                size = onlineSmallEmojiResManager2.LJI().size();
                            }
                            return size;
                        }

                        @Override // com.ss.android.ugc.aweme.emoji.interfaces.ISmallEmojiAdapter
                        public final String LJ(String str3) {
                            if (str3 != null) {
                                return (String) ((LinkedHashMap) OnlineSmallEmojiResManager.LJIILIIL.LIZJ.getValue()).get(str3);
                            }
                            return null;
                        }

                        @Override // com.ss.android.ugc.aweme.emoji.interfaces.ISmallEmojiAdapter
                        public final boolean isValidEmojiText(String str3) {
                            boolean z = false;
                            if (str3 == null) {
                                return false;
                            }
                            CharSequence charSequence = (CharSequence) ((LinkedHashMap) OnlineSmallEmojiResManager.LJIILIIL.LIZIZ.getValue()).get(str3);
                            if (charSequence == null || charSequence.length() == 0) {
                                z = true;
                            }
                            return !z;
                        }

                        @Override // com.ss.android.ugc.aweme.emoji.interfaces.ISmallEmojiAdapter
                        public final String LIZ(String str3) {
                            String strReplace;
                            C967770bBM c967770bBM;
                            C967770bBM c967770bBM2;
                            Map<String, GifSmallEmojiInfo> mapLIZ;
                            GifSmallEmojiInfo gifSmallEmojiInfo;
                            if (str3 != null) {
                                strReplace = new Regex("[\\[\\]]").replace(str3, "");
                            } else {
                                strReplace = null;
                            }
                            if (strReplace == null) {
                                return null;
                            }
                            int i = C1739920vGl.LIZ().LIZIZ.getInt("key_small_emoji_resource_id", 0);
                            if (i > 0 && (c967770bBM = C1742410vKm.LIZ) != null && i == c967770bBM.LIZIZ()) {
                                if (strReplace.length() == 0 || (c967770bBM2 = C1742410vKm.LIZ) == null || (mapLIZ = c967770bBM2.LIZ()) == null || (gifSmallEmojiInfo = mapLIZ.get(strReplace)) == null) {
                                    return null;
                                }
                                return gifSmallEmojiInfo.LIZ();
                            }
                            IMLog.i("AnimationSmallEmojiManager", "小表情版本号未对齐");
                            return null;
                        }

                        @Override // com.ss.android.ugc.aweme.emoji.interfaces.ISmallEmojiAdapter
                        public final String LJFF(String str3) {
                            C967770bBM c967770bBM;
                            C967770bBM c967770bBM2;
                            String strLJIIJJI = OnlineSmallEmojiResManager.LJIILIIL.LJIIJJI(str3);
                            if (strLJIIJJI != null && (c967770bBM = C1742410vKm.LIZ) != null) {
                                int iLIZLLL = c967770bBM.LIZLLL();
                                int i = C1739920vGl.LIZ().LIZIZ.getInt("key_small_emoji_resource_id", 0);
                                if (i > 0 && (c967770bBM2 = C1742410vKm.LIZ) != null && i == c967770bBM2.LIZIZ()) {
                                    String strSubstringBefore = StringsKt__StringsKt.substringBefore(strLJIIJJI, ".", "");
                                    if (strSubstringBefore.length() != 0) {
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append(strSubstringBefore);
                                        sb.append(".webp");
                                        String strRelease = StringBuilderCache.release(sb);
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append(C1742410vKm.LIZ());
                                        sb2.append(iLIZLLL);
                                        sb2.append('/');
                                        String strRelease2 = StringBuilderCache.release(sb2);
                                        StringBuilder sb3 = StringBuilderCache.get();
                                        sb3.append(strRelease2);
                                        sb3.append(strRelease);
                                        return StringBuilderCache.release(sb3);
                                    }
                                    return null;
                                }
                                IMLog.i("AnimationSmallEmojiManager", "小表情版本号未对齐");
                                return null;
                            }
                            return null;
                        }

                        @Override // com.ss.android.ugc.aweme.emoji.interfaces.ISmallEmojiAdapter
                        public final Drawable getTabIcon(Context context) {
                            String str3;
                            Drawable drawable;
                            Bitmap bitmapLIZIZ;
                            OnlineSmallEmojiResManager onlineSmallEmojiResManager = OnlineSmallEmojiResManager.LJIILIIL;
                            if (context == null) {
                                onlineSmallEmojiResManager.getClass();
                            } else {
                                C1743080vLr c1743080vLr = onlineSmallEmojiResManager.LIZ;
                                if (c1743080vLr != null) {
                                    str3 = c1743080vLr.LIZJ;
                                } else {
                                    str3 = null;
                                }
                                if (str3 != null) {
                                    C1743040vLn c1743040vLn = onlineSmallEmojiResManager.LJI;
                                    if (c1743040vLn != null && (bitmapLIZIZ = C1743040vLn.LIZIZ(c1743040vLn, str3, null, 6)) != null) {
                                        return new BitmapDrawable(context.getResources(), bitmapLIZIZ);
                                    }
                                    Resources resources = context.getResources();
                                    if (resources != null && (drawable = resources.getDrawable(R.drawable.__res_0x7f081c2c)) != null) {
                                        return drawable;
                                    }
                                }
                                Resources resources2 = context.getResources();
                                if (resources2 != null) {
                                    return resources2.getDrawable(R.drawable.__res_0x7f081c2c);
                                }
                            }
                            return null;
                        }

                        @Override // com.ss.android.ugc.aweme.emoji.interfaces.ISmallEmojiAdapter
                        public final void bindBaseEmoji(RemoteImageView remoteImageView, BaseEmoji baseEmoji) {
                            LIZJ(remoteImageView, baseEmoji, null, null);
                        }

                        @Override // com.ss.android.ugc.aweme.emoji.interfaces.ISmallEmojiAdapter
                        public final Drawable getRealDrawable(Context context, String str3) {
                            return LIZLLL(context, str3, ReplaceStrategy.DOUYIN_EMOJI);
                        }

                        @Override // com.ss.android.ugc.aweme.emoji.interfaces.ISmallEmojiAdapter
                        public final Bitmap LIZIZ(Context context, String str3) {
                            if (str3 != null && str3.length() != 0) {
                                return LJI(str3, ReplaceStrategy.DOUYIN_EMOJI);
                            }
                            return null;
                        }

                        public static Bitmap LJI(String str3, ReplaceStrategy replaceStrategy) {
                            int i = C1742400vKl.LIZ[replaceStrategy.ordinal()];
                            if (i != 1) {
                                if (i != 2) {
                                    if (i != 3) {
                                        return null;
                                    }
                                    Bitmap bitmapLIZJ = SystemEmojiResManager.LJ.LIZJ(str3);
                                    if (bitmapLIZJ != null) {
                                        return bitmapLIZJ;
                                    }
                                    return OnlineSmallEmojiResManager.LJIILIIL.LJIIIZ(str3);
                                }
                                return OnlineSmallEmojiResManager.LJIILIIL.LJIIIZ(str3);
                            }
                            return SystemEmojiResManager.LJ.LIZJ(str3);
                        }

                        @Override // com.ss.android.ugc.aweme.emoji.interfaces.ISmallEmojiAdapter
                        public final List<BaseEmoji> loadBaseEmoji(int i, int i2) {
                            OnlineSmallEmojiResManager onlineSmallEmojiResManager = OnlineSmallEmojiResManager.LJIILIIL;
                            synchronized (onlineSmallEmojiResManager) {
                                if (!onlineSmallEmojiResManager.LJIIIIZZ()) {
                                    return new ArrayList();
                                }
                                ArrayList arrayList = new ArrayList();
                                if (i >= onlineSmallEmojiResManager.LJI().size()) {
                                    return arrayList;
                                }
                                int i3 = 0;
                                for (Map.Entry<String, String> entry : onlineSmallEmojiResManager.LJI().entrySet()) {
                                    if (i3 >= i && i3 < i + i2) {
                                        BaseEmoji baseEmoji = new BaseEmoji();
                                        baseEmoji.LIZJ = entry.getKey();
                                        baseEmoji.LIZIZ = onlineSmallEmojiResManager.LJII(entry.getValue());
                                        baseEmoji.LJ = (String) ((LinkedHashMap) onlineSmallEmojiResManager.LJFF.getValue()).get(baseEmoji.getText());
                                        arrayList.add(baseEmoji);
                                    }
                                    i3++;
                                    if (i3 >= i + i2) {
                                        break;
                                    }
                                }
                                int size = i2 - arrayList.size();
                                if (size > 0) {
                                    for (int i4 = 0; i4 < size; i4++) {
                                        arrayList.add(new BaseEmoji());
                                    }
                                }
                                return arrayList;
                            }
                        }

                        @Override // com.ss.android.ugc.aweme.emoji.interfaces.ISmallEmojiAdapter
                        public final List<BaseEmoji> loadBaseEmojiAndEnsureSize(List<String> list, int i) {
                            boolean z;
                            if (list != null) {
                                OnlineSmallEmojiResManager onlineSmallEmojiResManager = OnlineSmallEmojiResManager.LJIILIIL;
                                synchronized (onlineSmallEmojiResManager) {
                                    if (!onlineSmallEmojiResManager.LJIIIIZZ()) {
                                        return new ArrayList();
                                    }
                                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                                    for (String str3 : list) {
                                        String str4 = onlineSmallEmojiResManager.LJI().get(str3);
                                        if (str4 != null && str4.length() != 0) {
                                            z = false;
                                        } else {
                                            z = true;
                                        }
                                        if (!z) {
                                            linkedHashMap.put(str3, str4);
                                        }
                                    }
                                    if (linkedHashMap.size() < i) {
                                        LinkedHashMap<String, String> linkedHashMapLJI = onlineSmallEmojiResManager.LJI();
                                        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                                        for (Map.Entry<String, String> entry : linkedHashMapLJI.entrySet()) {
                                            if (!linkedHashMap.keySet().contains(entry.getKey())) {
                                                linkedHashMap2.put(entry.getKey(), entry.getValue());
                                            }
                                        }
                                        for (Map.Entry entry2 : CollectionsKt___CollectionsKt.take(linkedHashMap2.entrySet(), i - linkedHashMap.size())) {
                                            linkedHashMap.put(entry2.getKey(), entry2.getValue());
                                        }
                                    }
                                    ArrayList arrayList = new ArrayList();
                                    for (Map.Entry entry3 : linkedHashMap.entrySet()) {
                                        BaseEmoji baseEmoji = new BaseEmoji();
                                        baseEmoji.LIZJ = (String) entry3.getKey();
                                        baseEmoji.LIZIZ = onlineSmallEmojiResManager.LJII((String) entry3.getValue());
                                        baseEmoji.LJ = (String) ((LinkedHashMap) onlineSmallEmojiResManager.LJFF.getValue()).get(baseEmoji.getText());
                                        arrayList.add(baseEmoji);
                                    }
                                    return arrayList;
                                }
                            }
                            return new ArrayList();
                        }

                        @Override // com.ss.android.ugc.aweme.emoji.interfaces.ISmallEmojiAdapter
                        public final Drawable LIZLLL(Context context, String str3, ReplaceStrategy replaceStrategy) {
                            Bitmap bitmapLJI;
                            Intrinsics.checkNotNullParameter(replaceStrategy, "replaceStrategy");
                            if (context != null && str3 != null && str3.length() != 0 && (bitmapLJI = LJI(str3, replaceStrategy)) != null) {
                                return new BitmapDrawable(context.getResources(), bitmapLJI);
                            }
                            return null;
                        }

                        @Override // com.ss.android.ugc.aweme.emoji.interfaces.ISmallEmojiAdapter
                        public final void LIZJ(RemoteImageView remoteImageView, BaseEmoji baseEmoji, C1752580vbB c1752580vbB, Function2 function2) {
                            boolean z;
                            if (remoteImageView != null && baseEmoji != null) {
                                String localFilePath = baseEmoji.getLocalFilePath();
                                if (localFilePath != null && localFilePath.length() != 0) {
                                    z = false;
                                } else {
                                    z = true;
                                }
                                if (!z) {
                                    OnlineSmallEmojiResManager.LJIILIIL.LIZIZ(remoteImageView, baseEmoji, c1752580vbB, function2);
                                    return;
                                }
                                IMLog.i("use onlineAdapter, but localFilePath is null");
                                if (baseEmoji.LIZ <= 0) {
                                    return;
                                }
                                remoteImageView.setImageResource(baseEmoji.LIZ);
                            }
                        }
                    };
                    IMLog.i("EmojiResHelper init online adapter");
                }
            }
        } else {
            ISmallEmojiAdapter iSmallEmojiAdapter2 = this.LIZ;
            if (iSmallEmojiAdapter2 == null || (iSmallEmojiAdapter2 instanceof C1742380vKj)) {
                synchronized (this) {
                    final Context contextLIZJ = C1740710vI2.LIZJ();
                    this.LIZ = new ISmallEmojiAdapter(contextLIZJ) { // from class: X.0vNP
                        public static final Integer[] LJ = {Integer.valueOf(R.drawable.im_e1), Integer.valueOf(R.drawable.im_e2), Integer.valueOf(R.drawable.im_e3), Integer.valueOf(R.drawable.im_e4), Integer.valueOf(R.drawable.im_e5), Integer.valueOf(R.drawable.im_e6), Integer.valueOf(R.drawable.im_e7), Integer.valueOf(R.drawable.im_e8), Integer.valueOf(R.drawable.im_e9), Integer.valueOf(R.drawable.im_e10), Integer.valueOf(R.drawable.im_e11), Integer.valueOf(R.drawable.im_e12), Integer.valueOf(R.drawable.im_e13), Integer.valueOf(R.drawable.im_e14), Integer.valueOf(R.drawable.im_e15), Integer.valueOf(R.drawable.im_e16), Integer.valueOf(R.drawable.im_e17), Integer.valueOf(R.drawable.im_e18), Integer.valueOf(R.drawable.im_e19), Integer.valueOf(R.drawable.im_e20), Integer.valueOf(R.drawable.im_e21), Integer.valueOf(R.drawable.im_e22), Integer.valueOf(R.drawable.im_e23), Integer.valueOf(R.drawable.im_e24), Integer.valueOf(R.drawable.im_e25), Integer.valueOf(R.drawable.im_e26), Integer.valueOf(R.drawable.im_e27), Integer.valueOf(R.drawable.im_e28), Integer.valueOf(R.drawable.im_e29), Integer.valueOf(R.drawable.im_e30), Integer.valueOf(R.drawable.im_e31), Integer.valueOf(R.drawable.im_e32), Integer.valueOf(R.drawable.im_e33), Integer.valueOf(R.drawable.im_e34), Integer.valueOf(R.drawable.im_e35), Integer.valueOf(R.drawable.im_e36), Integer.valueOf(R.drawable.im_e37), Integer.valueOf(R.drawable.im_e38), Integer.valueOf(R.drawable.im_e39), Integer.valueOf(R.drawable.im_e40), Integer.valueOf(R.drawable.im_e41), Integer.valueOf(R.drawable.im_e42), Integer.valueOf(R.drawable.im_e43), Integer.valueOf(R.drawable.im_e44), Integer.valueOf(R.drawable.im_e45), Integer.valueOf(R.drawable.im_e46), Integer.valueOf(R.drawable.im_e47), Integer.valueOf(R.drawable.im_e48), Integer.valueOf(R.drawable.im_e49), Integer.valueOf(R.drawable.im_e50), Integer.valueOf(R.drawable.im_e51), Integer.valueOf(R.drawable.im_e52), Integer.valueOf(R.drawable.im_e53), Integer.valueOf(R.drawable.im_e54), Integer.valueOf(R.drawable.im_e55), Integer.valueOf(R.drawable.im_e56), Integer.valueOf(R.drawable.im_e57), Integer.valueOf(R.drawable.im_e58), Integer.valueOf(R.drawable.im_e59), Integer.valueOf(R.drawable.im_e60), Integer.valueOf(R.drawable.im_e61), Integer.valueOf(R.drawable.im_e62), Integer.valueOf(R.drawable.im_e63), Integer.valueOf(R.drawable.im_e64), Integer.valueOf(R.drawable.im_e65), Integer.valueOf(R.drawable.im_e66), Integer.valueOf(R.drawable.im_e67), Integer.valueOf(R.drawable.im_e68), Integer.valueOf(R.drawable.im_e69), Integer.valueOf(R.drawable.im_e70), Integer.valueOf(R.drawable.im_e71), Integer.valueOf(R.drawable.im_e72), Integer.valueOf(R.drawable.im_e73), Integer.valueOf(R.drawable.im_e74), Integer.valueOf(R.drawable.im_e75), Integer.valueOf(R.drawable.im_e76), Integer.valueOf(R.drawable.im_e77), Integer.valueOf(R.drawable.im_e78), Integer.valueOf(R.drawable.im_e79), Integer.valueOf(R.drawable.im_e80), Integer.valueOf(R.drawable.im_e81), Integer.valueOf(R.drawable.im_e82), Integer.valueOf(R.drawable.im_e83), Integer.valueOf(R.drawable.im_e84), Integer.valueOf(R.drawable.im_e85), Integer.valueOf(R.drawable.im_e86), Integer.valueOf(R.drawable.im_e87), Integer.valueOf(R.drawable.im_e88), Integer.valueOf(R.drawable.im_e89), Integer.valueOf(R.drawable.im_e90), Integer.valueOf(R.drawable.im_e91), Integer.valueOf(R.drawable.im_e92), Integer.valueOf(R.drawable.im_e93), Integer.valueOf(R.drawable.im_e94), Integer.valueOf(R.drawable.im_e95), Integer.valueOf(R.drawable.im_e96), Integer.valueOf(R.drawable.im_e97), Integer.valueOf(R.drawable.im_e98), Integer.valueOf(R.drawable.im_e99), Integer.valueOf(R.drawable.im_e100), Integer.valueOf(R.drawable.im_e101), Integer.valueOf(R.drawable.im_e102), Integer.valueOf(R.drawable.im_e103), Integer.valueOf(R.drawable.im_e104), Integer.valueOf(R.drawable.im_e105), Integer.valueOf(R.drawable.im_e106), Integer.valueOf(R.drawable.im_e107), Integer.valueOf(R.drawable.im_e108), Integer.valueOf(R.drawable.im_e109), Integer.valueOf(R.drawable.im_e110), Integer.valueOf(R.drawable.im_e111), Integer.valueOf(R.drawable.im_e112), Integer.valueOf(R.drawable.im_e113), Integer.valueOf(R.drawable.im_e114), Integer.valueOf(R.drawable.im_e115), Integer.valueOf(R.drawable.im_e116), Integer.valueOf(R.drawable.im_e117), Integer.valueOf(R.drawable.im_e118), Integer.valueOf(R.drawable.im_e119), Integer.valueOf(R.drawable.im_e120), Integer.valueOf(R.drawable.im_e121), Integer.valueOf(R.drawable.im_e122), Integer.valueOf(R.drawable.im_e123), Integer.valueOf(R.drawable.im_e124), Integer.valueOf(R.drawable.im_e125), Integer.valueOf(R.drawable.im_e126), Integer.valueOf(R.drawable.im_e127), Integer.valueOf(R.drawable.im_e128), Integer.valueOf(R.drawable.im_e129), Integer.valueOf(R.drawable.im_e130), Integer.valueOf(R.drawable.im_e131), Integer.valueOf(R.drawable.im_e132), Integer.valueOf(R.drawable.im_e133), Integer.valueOf(R.drawable.im_e134), Integer.valueOf(R.drawable.im_e135), Integer.valueOf(R.drawable.im_e136), Integer.valueOf(R.drawable.im_e137), Integer.valueOf(R.drawable.im_e138), Integer.valueOf(R.drawable.im_e139), Integer.valueOf(R.drawable.im_e140), Integer.valueOf(R.drawable.im_e141), Integer.valueOf(R.drawable.im_e142), Integer.valueOf(R.drawable.im_e143), Integer.valueOf(R.drawable.im_e144), Integer.valueOf(R.drawable.im_e145), Integer.valueOf(R.drawable.im_e146), Integer.valueOf(R.drawable.im_e147), Integer.valueOf(R.drawable.im_e148), Integer.valueOf(R.drawable.im_e149), Integer.valueOf(R.drawable.im_e150)};
                        public volatile Map<String, Integer> LIZ;
                        public final String[] LIZIZ;
                        public final Map<String, String> LIZJ;
                        public final CopyOnWriteArrayList<String> LIZLLL;

                        @Override // com.ss.android.ugc.aweme.emoji.interfaces.ISmallEmojiAdapter
                        public final String LIZ(String str3) {
                            return null;
                        }

                        @Override // com.ss.android.ugc.aweme.emoji.interfaces.ISmallEmojiAdapter
                        public final String LJFF(String str3) {
                            return null;
                        }

                        @Override // com.ss.android.ugc.aweme.emoji.interfaces.ISmallEmojiAdapter
                        public final String getEmojiResourceMd5() {
                            return null;
                        }

                        @Override // com.ss.android.ugc.aweme.emoji.interfaces.ISmallEmojiAdapter
                        public final int getAllEmojiCount() {
                            LJI();
                            return this.LIZLLL.size();
                        }

                        /* JADX WARN: Removed duplicated region for block: B:42:0x00d1 A[Catch: all -> 0x00dc, TryCatch #0 {, blocks: (B:9:0x000e, B:11:0x0012, B:13:0x0015, B:15:0x0019, B:17:0x003b, B:19:0x0043, B:21:0x004d, B:23:0x0054, B:25:0x0058, B:27:0x0083, B:29:0x008b, B:30:0x0091, B:32:0x0095, B:33:0x00a8, B:35:0x00b0, B:36:0x00b7, B:38:0x00bb, B:40:0x00c1, B:41:0x00cb, B:42:0x00d1, B:43:0x00d6), top: B:50:0x000e }] */
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final void LJI() {
                            /*
                                Method dump skipped, instructions count: 224
                                To view this dump add '--comments-level debug' option
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.C1744040vNP.LJI():void");
                        }

                        @Override // com.ss.android.ugc.aweme.emoji.interfaces.ISmallEmojiAdapter
                        public final String LJ(String str3) {
                            if (str3 != null) {
                                return (String) ((LinkedHashMap) this.LIZJ).get(str3);
                            }
                            return null;
                        }

                        @Override // com.ss.android.ugc.aweme.emoji.interfaces.ISmallEmojiAdapter
                        public final boolean isValidEmojiText(String str3) {
                            if (str3 == null || LJIIIIZZ(str3) <= 0) {
                                return false;
                            }
                            return true;
                        }

                        public final int LJIIIIZZ(String str3) {
                            Integer num;
                            if (TextUtils.isEmpty(str3)) {
                                return 0;
                            }
                            LJI();
                            Map<String, Integer> map = this.LIZ;
                            if (map == null || (num = (Integer) ((HashMap) map).get(str3)) == null) {
                                return 0;
                            }
                            return num.intValue();
                        }

                        @Override // com.ss.android.ugc.aweme.emoji.interfaces.ISmallEmojiAdapter
                        public final Drawable getTabIcon(Context context) {
                            Resources resources;
                            if (context != null && (resources = context.getResources()) != null) {
                                return resources.getDrawable(R.drawable.__res_0x7f081c2c);
                            }
                            return null;
                        }

                        {
                            Intrinsics.checkNotNullParameter(contextLIZJ, "context");
                            this.LIZJ = new LinkedHashMap();
                            this.LIZLLL = new CopyOnWriteArrayList<>();
                            String[] strArr = this.LIZIZ;
                            if (strArr == null || strArr.length == 0) {
                                this.LIZIZ = contextLIZJ.getResources().getStringArray(R.array.__res_0x7f030020);
                            }
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.String] */
                        /* JADX WARN: Type inference failed for: r3v8, types: [int] */
                        public static int LJII(String str3) throws IllegalAccessException, IllegalArgumentException {
                            int i;
                            int i2;
                            String str4 = "c.s.a.u.aw.em.sma3.loc19";
                            if (str3 == null) {
                                return -1;
                            }
                            try {
                                str4 = R$drawable.class.getField(str3).getInt(R$drawable.class);
                                i2 = str4;
                            } catch (IllegalAccessException e) {
                                CatcherTrace.reportThrowable(e, str4, "gidbres4na", "java/lang/IllegalAccessException", ProfileManager.VERSION);
                                IMLog.LIZLLL("LocalSmallEmojiAdapter", "getIdByResName  IllegalAccessException error", e);
                                i = 0;
                                IMLog.i("LocalSmallEmojiAdapter", "getIdByResName  result id=" + i + ", resName=" + str3);
                                i2 = i;
                                return i2;
                            } catch (IllegalArgumentException e2) {
                                CatcherTrace.reportThrowable(e2, str4, "gidbres4na", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
                                IMLog.LIZLLL("LocalSmallEmojiAdapter", "getIdByResName  IllegalArgumentException error", e2);
                                i = 0;
                                IMLog.i("LocalSmallEmojiAdapter", "getIdByResName  result id=" + i + ", resName=" + str3);
                                i2 = i;
                                return i2;
                            } catch (NoSuchFieldException e3) {
                                CatcherTrace.reportThrowable(e3, str4, "gidbres4na", "java/lang/NoSuchFieldException", ProfileManager.VERSION);
                                IMLog.LIZLLL("LocalSmallEmojiAdapter", "getIdByResName  NoSuchFieldException error", e3);
                                i = 0;
                                IMLog.i("LocalSmallEmojiAdapter", "getIdByResName  result id=" + i + ", resName=" + str3);
                                i2 = i;
                                return i2;
                            } catch (SecurityException e4) {
                                CatcherTrace.reportThrowable(e4, str4, "gidbres4na", "java/lang/SecurityException", ProfileManager.VERSION);
                                IMLog.LIZLLL("LocalSmallEmojiAdapter", "getIdByResName  SecurityException error", e4);
                                i = 0;
                                IMLog.i("LocalSmallEmojiAdapter", "getIdByResName  result id=" + i + ", resName=" + str3);
                                i2 = i;
                                return i2;
                            }
                            if (str4 == 0) {
                                i = str4;
                                IMLog.i("LocalSmallEmojiAdapter", "getIdByResName  result id=" + i + ", resName=" + str3);
                                i2 = i;
                            }
                            return i2;
                        }

                        @Override // com.ss.android.ugc.aweme.emoji.interfaces.ISmallEmojiAdapter
                        public final Drawable getRealDrawable(Context context, String str3) {
                            return LIZLLL(context, str3, ReplaceStrategy.DOUYIN_EMOJI);
                        }

                        @Override // com.ss.android.ugc.aweme.emoji.interfaces.ISmallEmojiAdapter
                        public final void bindBaseEmoji(RemoteImageView remoteImageView, BaseEmoji baseEmoji) {
                            if (remoteImageView != null && baseEmoji != null && baseEmoji.LIZ > 0) {
                                remoteImageView.setImageResource(baseEmoji.LIZ);
                            }
                        }

                        @Override // com.ss.android.ugc.aweme.emoji.interfaces.ISmallEmojiAdapter
                        public final Bitmap LIZIZ(Context context, String str3) {
                            boolean z;
                            int iLJIIIIZZ;
                            if (context != null) {
                                if (str3 != null && str3.length() != 0) {
                                    z = false;
                                } else {
                                    z = true;
                                }
                                if (!z && (iLJIIIIZZ = LJIIIIZZ(str3)) > 0) {
                                    try {
                                        BitmapFactory.Options options = new BitmapFactory.Options();
                                        options.inScaled = true;
                                        options.inDensity = BalanceExecutionNormalLow.ID;
                                        options.inTargetDensity = context.getResources().getDisplayMetrics().densityDpi;
                                        return BitmapFactory.decodeResource(context.getResources(), iLJIIIIZZ, options);
                                    } catch (Exception e) {
                                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.em.sma3.loc19", "getRealBitmap", "java/lang/Exception", ProfileManager.VERSION);
                                        return null;
                                    }
                                }
                                return null;
                            }
                            return null;
                        }

                        @Override // com.ss.android.ugc.aweme.emoji.interfaces.ISmallEmojiAdapter
                        public final List<BaseEmoji> loadBaseEmoji(int i, int i2) throws IllegalAccessException, IllegalArgumentException {
                            String str3;
                            int iLJII;
                            String str4;
                            ArrayList arrayList = new ArrayList();
                            int i3 = i2 + i;
                            while (i < i3) {
                                BaseEmoji baseEmoji = new BaseEmoji();
                                LJI();
                                CopyOnWriteArrayList<String> copyOnWriteArrayList = this.LIZLLL;
                                String str5 = "";
                                if (i >= copyOnWriteArrayList.size()) {
                                    str3 = "";
                                } else {
                                    String str6 = copyOnWriteArrayList.get(i);
                                    Intrinsics.checkNotNullExpressionValue(str6, "get(...)");
                                    str3 = str6;
                                }
                                baseEmoji.LIZJ = str3;
                                if (((Boolean) FixLocalSmallEmojiSetting.LIZ.getValue()).booleanValue() && i < 150) {
                                    iLJII = LJ[i].intValue();
                                } else {
                                    String str7 = String.format("im_e%d", Arrays.copyOf(new Object[]{Integer.valueOf(i + 1)}, 1));
                                    Intrinsics.checkNotNullExpressionValue(str7, "format(...)");
                                    iLJII = LJII(str7);
                                }
                                baseEmoji.LIZ = iLJII;
                                LJI();
                                CopyOnWriteArrayList<String> copyOnWriteArrayList2 = this.LIZLLL;
                                if (i < copyOnWriteArrayList2.size()) {
                                    String str8 = copyOnWriteArrayList2.get(i);
                                    Intrinsics.checkNotNullExpressionValue(str8, "get(...)");
                                    str5 = str8;
                                }
                                if (TextUtils.isEmpty(str5)) {
                                    str4 = null;
                                } else {
                                    LJI();
                                    str4 = (String) ((LinkedHashMap) this.LIZJ).get(str5);
                                }
                                baseEmoji.LJ = str4;
                                arrayList.add(baseEmoji);
                                i++;
                            }
                            return arrayList;
                        }

                        @Override // com.ss.android.ugc.aweme.emoji.interfaces.ISmallEmojiAdapter
                        public final List<BaseEmoji> loadBaseEmojiAndEnsureSize(List<String> list, int i) {
                            String str3;
                            if (list == null) {
                                return new ArrayList();
                            }
                            LJI();
                            ArrayList arrayList = new ArrayList();
                            for (String str4 : list) {
                                if (LJIIIIZZ(str4) > 0) {
                                    arrayList.add(str4);
                                }
                            }
                            if (arrayList.size() < i) {
                                Iterator<String> it = this.LIZLLL.iterator();
                                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                                while (it.hasNext()) {
                                    String next = it.next();
                                    if (!arrayList.contains(next)) {
                                        arrayList.add(next);
                                    }
                                    if (arrayList.size() >= i) {
                                        break;
                                    }
                                }
                            }
                            ArrayList arrayList2 = new ArrayList();
                            Iterator it2 = arrayList.iterator();
                            Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                            while (it2.hasNext()) {
                                Object next2 = it2.next();
                                Intrinsics.checkNotNullExpressionValue(next2, "next(...)");
                                String str5 = (String) next2;
                                BaseEmoji baseEmoji = new BaseEmoji();
                                baseEmoji.LIZJ = str5;
                                baseEmoji.LIZ = LJIIIIZZ(str5);
                                if (TextUtils.isEmpty(str5)) {
                                    str3 = null;
                                } else {
                                    LJI();
                                    str3 = (String) ((LinkedHashMap) this.LIZJ).get(str5);
                                }
                                baseEmoji.LJ = str3;
                                arrayList2.add(baseEmoji);
                            }
                            return arrayList2;
                        }

                        @Override // com.ss.android.ugc.aweme.emoji.interfaces.ISmallEmojiAdapter
                        public final Drawable LIZLLL(Context context, String str3, ReplaceStrategy replaceStrategy) {
                            int iLJIIIIZZ;
                            Intrinsics.checkNotNullParameter(replaceStrategy, "replaceStrategy");
                            if (context != null && str3 != null && str3.length() != 0 && replaceStrategy.replaceDouyinEmoji() && (iLJIIIIZZ = LJIIIIZZ(str3)) > 0) {
                                return context.getResources().getDrawable(iLJIIIIZZ);
                            }
                            return null;
                        }

                        @Override // com.ss.android.ugc.aweme.emoji.interfaces.ISmallEmojiAdapter
                        public final void LIZJ(RemoteImageView remoteImageView, BaseEmoji baseEmoji, C1752580vbB c1752580vbB, Function2 function2) {
                            bindBaseEmoji(remoteImageView, baseEmoji);
                        }
                    };
                    IMLog.i("EmojiResHelper init local adapter");
                }
            }
        }
        if (this.LJFF == 0 && SmallEmojiLoadingSetting.LIZJ && this.LIZJ.getValue() != null && this.LIZLLL.getValue() != null) {
            double dRandom = Math.random();
            Double d = (Double) this.LIZLLL.getValue();
            Intrinsics.checkNotNull(d);
            if (dRandom <= d.doubleValue() && System.currentTimeMillis() - C1739920vGl.LIZ().LIZ.getLong("key_system_small_emoji_loading_time", 0L) > ((Number) this.LJ.getValue()).longValue() && this.LIZIZ.getValue() != null) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                long jLIZLLL = (jUptimeMillis - platformAbility.getBootLog().LIZLLL()) / 1000;
                Long l = (Long) this.LIZIZ.getValue();
                Intrinsics.checkNotNull(l);
                if (jLIZLLL > l.longValue()) {
                    ISmallEmojiAdapter iSmallEmojiAdapter3 = this.LIZ;
                    Intrinsics.checkNotNull(iSmallEmojiAdapter3);
                    HashMap map = new HashMap();
                    if (iSmallEmojiAdapter3 instanceof C1744040vNP) {
                        str = "local_emoji";
                    } else {
                        str = "online_emoji";
                    }
                    OnlineSmallEmojiResManager onlineSmallEmojiResManager = OnlineSmallEmojiResManager.LJIILIIL;
                    C1743040vLn c1743040vLn = onlineSmallEmojiResManager.LJI;
                    String str3 = "";
                    if (c1743040vLn != null) {
                        C1743080vLr c1743080vLr = c1743040vLn.LIZ;
                        if (c1743080vLr == null) {
                            str2 = "";
                        } else {
                            str2 = c1743080vLr.LIZ;
                            if (str2 != null) {
                            }
                        }
                        str3 = str2;
                    }
                    int i = onlineSmallEmojiResManager.LJIIIZ;
                    map.put("source", str);
                    map.put("md5", str3);
                    map.put("preload_state", String.valueOf(i));
                    map.put("boot_time_interval_now", String.valueOf(jLIZLLL));
                    Lazy lazy = EmojiBusinessMobHelper.LIZ;
                    C1849320y7D c1849320y7DLJI = platformAbility.getMobEvent().LJI();
                    c1849320y7DLJI.LJJIFFI("source", (String) map.get("source"));
                    c1849320y7DLJI.LJJIFFI("preload_state", (String) map.get("preload_state"));
                    c1849320y7DLJI.LJJIFFI("md5", (String) map.get("md5"));
                    c1849320y7DLJI.LJJIFFI("boot_time_interval_now", (String) map.get("boot_time_interval_now"));
                    platformAbility.getMobEvent().onEventV3("little_emoji_resource", c1849320y7DLJI.builder());
                    this.LJFF = 1;
                    C1739920vGl c1739920vGlLIZ = C1739920vGl.LIZ();
                    c1739920vGlLIZ.LIZ.edit().putLong("key_system_small_emoji_loading_time", System.currentTimeMillis()).apply();
                }
            }
        }
        ISmallEmojiAdapter iSmallEmojiAdapter4 = this.LIZ;
        Intrinsics.checkNotNull(iSmallEmojiAdapter4);
        return iSmallEmojiAdapter4;
    }

    @Override // com.ss.android.ugc.aweme.emoji.interfaces.ISmallEmojiAdapter
    public final String LIZ(String str) {
        return LJI().LIZ(str);
    }

    @Override // com.ss.android.ugc.aweme.emoji.interfaces.ISmallEmojiAdapter
    public final String LJ(String str) {
        return LJI().LJ(str);
    }

    @Override // com.ss.android.ugc.aweme.emoji.interfaces.ISmallEmojiAdapter
    public final String LJFF(String str) {
        return LJI().LJFF(str);
    }

    @Override // com.ss.android.ugc.aweme.emoji.interfaces.ISmallEmojiAdapter
    public final Drawable getTabIcon(Context context) {
        return LJI().getTabIcon(context);
    }

    @Override // com.ss.android.ugc.aweme.emoji.interfaces.ISmallEmojiAdapter
    public final boolean isValidEmojiText(String str) {
        return LJI().isValidEmojiText(str);
    }

    @Override // com.ss.android.ugc.aweme.emoji.interfaces.ISmallEmojiAdapter
    public void bindBaseEmoji(RemoteImageView remoteImageView, BaseEmoji baseEmoji) {
        LJI().bindBaseEmoji(remoteImageView, baseEmoji);
    }

    @Override // com.ss.android.ugc.aweme.emoji.interfaces.ISmallEmojiAdapter
    public Drawable getRealDrawable(Context context, String str) {
        return LIZLLL(context, str, ReplaceStrategy.DOUYIN_EMOJI);
    }

    @Override // com.ss.android.ugc.aweme.emoji.interfaces.ISmallEmojiAdapter
    public final List<BaseEmoji> loadBaseEmoji(int i, int i2) {
        return LJI().loadBaseEmoji(i, i2);
    }

    @Override // com.ss.android.ugc.aweme.emoji.interfaces.ISmallEmojiAdapter
    public final List<BaseEmoji> loadBaseEmojiAndEnsureSize(List<String> list, int i) {
        return LJI().loadBaseEmojiAndEnsureSize(list, i);
    }

    @Override // com.ss.android.ugc.aweme.emoji.interfaces.ISmallEmojiAdapter
    public final Bitmap LIZIZ(Context context, String str) {
        try {
            return LJI().LIZIZ(context, str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.em.sma3.ut.emo6", "getRealBitmap", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    @Override // com.ss.android.ugc.aweme.emoji.interfaces.ISmallEmojiAdapter
    public final Drawable LIZLLL(Context context, String str, ReplaceStrategy replaceStrategy) throws Exception {
        Intrinsics.checkNotNullParameter(replaceStrategy, "replaceStrategy");
        try {
            return LJI().LIZLLL(context, str, replaceStrategy);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.em.sma3.ut.emo6", "grea1dra1", "java/lang/Exception", ProfileManager.VERSION);
            throw e;
        }
    }

    @Override // com.ss.android.ugc.aweme.emoji.interfaces.ISmallEmojiAdapter
    public final void LIZJ(RemoteImageView remoteImageView, BaseEmoji baseEmoji, C1752580vbB c1752580vbB, Function2 function2) {
        LJI().LIZJ(remoteImageView, baseEmoji, c1752580vbB, function2);
    }
}
