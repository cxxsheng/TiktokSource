package com.ss.android.ugc.aweme.im.sdk.relations;

import X.C1620740sAX;
import X.C1736990vC2;
import X.C1740710vI2;
import X.C1866600yZ5;
import X.C20553215Nv;
import X.C2355261H1l;
import X.C440190H7u;
import Y.ACallableS9S2100000_36;
import android.app.Application;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.common.references.CloseableReference;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.imagepipeline.bitmaps.SimpleBitmapReleaser;
import com.facebook.imagepipeline.image.CloseableBitmap;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.image.CloseableStaticBitmap;
import com.facebook.imagepipeline.image.ImmutableQualityInfo;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.im.commonresource.CommonResourceManager;
import com.ss.android.ugc.aweme.im.sdk.abtest.ContinueChatIconSetting;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.streak.constant.StreakState;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.aweme.im.widget.span.CenterImageSpan;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentMap;
import java.util.regex.Matcher;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes31.dex */
public final class ChatMilestoneUIManager {
    public static final Map<String, String> LIZ = new LinkedHashMap();
    public static final C2355261H1l<String, BitmapDrawable> LIZIZ = new C2355261H1l<>(50);
    public static final Map<String, Pair<Integer, Integer>> LIZJ;

    static {
        Integer numValueOf = Integer.valueOf(R.drawable.im_ic_purple_fire);
        Integer numValueOf2 = Integer.valueOf(R.drawable.im_ic_blue_fire);
        Integer numValueOf3 = Integer.valueOf(R.drawable.im_ic_gold_fire);
        Integer numValueOf4 = Integer.valueOf(R.drawable.im_ic_green_fire);
        Integer numValueOf5 = Integer.valueOf(R.drawable.im_ic_close_friend_fire);
        Integer numValueOf6 = Integer.valueOf(R.drawable.im_ic_new_friend);
        Integer numValueOf7 = Integer.valueOf(R.drawable.im_ic_close_friend_fire_disable);
        LIZJ = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("disable", new Pair(Integer.valueOf(R.drawable.im_ic_disable_fire_old), Integer.valueOf(R.drawable.im_ic_disable_fire))), TuplesKt.to(LiveAudienceAvatarConfig.DEFAULT, new Pair(Integer.valueOf(R.drawable.im_ic_red_fire_old), Integer.valueOf(R.drawable.im_ic_red_fire))), TuplesKt.to("purple", new Pair(numValueOf, numValueOf)), TuplesKt.to("blue", new Pair(numValueOf2, numValueOf2)), TuplesKt.to("gold", new Pair(numValueOf3, numValueOf3)), TuplesKt.to("green", new Pair(numValueOf4, numValueOf4)), TuplesKt.to("closeFriend", new Pair(numValueOf5, numValueOf5)), TuplesKt.to("newFriend", new Pair(numValueOf6, numValueOf6)), TuplesKt.to("disable_closeFriend", new Pair(numValueOf7, numValueOf7)));
    }

    public static String LJFF(String placeHolder) {
        Intrinsics.checkNotNullParameter(placeHolder, "placeHolder");
        StringBuilder sb = StringBuilderCache.get();
        sb.append('\\');
        sb.append("{");
        String strReplace$default = StringsKt__StringsJVMKt.replace$default(placeHolder, "{", StringBuilderCache.release(sb), false, 4, (Object) null);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append('\\');
        sb2.append("}");
        return StringsKt__StringsJVMKt.replace$default(strReplace$default, "}", StringBuilderCache.release(sb2), false, 4, (Object) null);
    }

    public static boolean LJI(String str) {
        if (str.length() != 0 && !StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "gray", false, 2, (Object) null) && !StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "disable", false, 2, (Object) null) && !StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "noIcon", false, 2, (Object) null)) {
            return true;
        }
        return false;
    }

    public static Drawable LIZJ(String level) {
        Integer second;
        Intrinsics.checkNotNullParameter(level, "level");
        Pair<Integer, Integer> pair = LIZJ.get(level);
        if (pair != null && (second = pair.getSecond()) != null) {
            return ContextCompat.getDrawable(C1740710vI2.LIZJ(), second.intValue());
        }
        if (LJI(level)) {
            return ContextCompat.getDrawable(C1740710vI2.LIZJ(), R.drawable.im_ic_red_fire);
        }
        return ContextCompat.getDrawable(C1740710vI2.LIZJ(), R.drawable.im_ic_disable_fire);
    }

    public static Matcher LJ(CharSequence charSequence, CharSequence charSequence2) {
        boolean z;
        boolean z2 = false;
        if (charSequence != null && charSequence.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            if (charSequence2 == null || ((String) charSequence2).length() == 0) {
                z2 = true;
            }
            if (!z2) {
                try {
                    return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(charSequence2.toString()).matcher(charSequence);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.rel.cha47", "gpla13holmat3", "java/lang/Exception", ProfileManager.VERSION);
                    return null;
                }
            }
            return null;
        }
        return null;
    }

    public static CloseableReference LJIIIIZZ(Bitmap bitmap, String str) {
        CloseableReference closeableReferenceOf = CloseableReference.of(new CloseableStaticBitmap(bitmap, SimpleBitmapReleaser.getInstance(), ImmutableQualityInfo.FULL_QUALITY, 0));
        if (closeableReferenceOf == null) {
            return null;
        }
        C1866600yZ5 c1866600yZ5 = C1866600yZ5.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("file://");
        sb.append(str);
        String key = StringBuilderCache.release(sb);
        c1866600yZ5.getClass();
        Intrinsics.checkNotNullParameter(key, "key");
        C1866600yZ5.LIZIZ.put(key, new WeakReference<>(closeableReferenceOf));
        return closeableReferenceOf;
    }

    @JvmStatic
    public static final Drawable LIZLLL(String level, String petElfInfo) {
        Intrinsics.checkNotNullParameter(level, "level");
        Intrinsics.checkNotNullParameter(petElfInfo, "petElfInfo");
        C2355261H1l<String, BitmapDrawable> c2355261H1l = LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(petElfInfo);
        sb.append(':');
        sb.append(level);
        BitmapDrawable bitmapDrawableLIZIZ = c2355261H1l.LIZIZ(StringBuilderCache.release(sb));
        if (bitmapDrawableLIZIZ != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("zyh 加载火花 ");
            sb2.append(petElfInfo);
            sb2.append(':');
            sb2.append(level);
            sb2.append(" 有缓存");
            IMLog.i(StringBuilderCache.release(sb2));
            return bitmapDrawableLIZIZ;
        }
        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) petElfInfo, new String[]{Constants.COLON_SEPARATOR}, false, 0, 6, (Object) null);
        if (listSplit$default.size() != 2) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("zyh 加载火花 list size is Not 2");
            sb3.append(listSplit$default);
            IMLog.i(StringBuilderCache.release(sb3));
            return null;
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append((String) listSplit$default.get(0));
        sb4.append('_');
        sb4.append((String) listSplit$default.get(1));
        String strRelease = StringBuilderCache.release(sb4);
        StringBuilder sb5 = StringBuilderCache.get();
        C1736990vC2 c1736990vC2 = CommonResourceManager.LIZ;
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("topIcon_");
        sb6.append(strRelease);
        sb5.append(CommonResourceManager.LIZ(StringBuilderCache.release(sb6), CommonResourceManager.SceneFrom.SCENE_STRATEGY.getValue()));
        sb5.append("/res");
        String strRelease2 = StringBuilderCache.release(sb5);
        if (TextUtils.isEmpty(strRelease2)) {
            IMLog.i("zyh 加载火花  ttt 文件不存在1");
        } else {
            File[] fileArrListFiles = new File(strRelease2).listFiles();
            if (fileArrListFiles != null) {
                Iterator it = ArrayIteratorKt.iterator(fileArrListFiles);
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    File file = (File) it.next();
                    if (file.isFile()) {
                        String name = file.getName();
                        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                        if (StringsKt__StringsJVMKt.startsWith$default(name, level, false, 2, null)) {
                            String absolutePath = file.getAbsolutePath();
                            if (absolutePath != null) {
                                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(absolutePath);
                                BitmapDrawable bitmapDrawable = new BitmapDrawable(C1740710vI2.LIZJ().getResources(), bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile);
                                if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile != null) {
                                    StringBuilder sb7 = StringBuilderCache.get();
                                    sb7.append("zyh 加载火花 ");
                                    sb7.append(petElfInfo);
                                    sb7.append(':');
                                    sb7.append(level);
                                    sb7.append(" 进行缓存");
                                    IMLog.i(StringBuilderCache.release(sb7));
                                    C2355261H1l<String, BitmapDrawable> c2355261H1l2 = LIZIZ;
                                    StringBuilder sb8 = StringBuilderCache.get();
                                    sb8.append(petElfInfo);
                                    sb8.append(':');
                                    sb8.append(level);
                                    c2355261H1l2.LIZJ(StringBuilderCache.release(sb8), bitmapDrawable);
                                }
                                return bitmapDrawable;
                            }
                        }
                    }
                }
            }
        }
        IMLog.i("zyh 加载火花  ttt 文件不存在2");
        return null;
    }

    public static void LIZ(String level, String petElfInfo, boolean z, Function1 function1) {
        Intrinsics.checkNotNullParameter(level, "level");
        Intrinsics.checkNotNullParameter(petElfInfo, "petElfInfo");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("zyh 加载火花  ttt getDrawableByLevel level");
        sb.append(level);
        sb.append(" petElfInfo");
        sb.append(petElfInfo);
        IMLog.LIZ(StringBuilderCache.release(sb));
        if (Intrinsics.areEqual(level, "noValue")) {
            IMLog.i("continuesChatNoLevel");
            function1.invoke(null);
        } else {
            LIZIZ(level, petElfInfo, z, function1);
        }
    }

    public static void LIZIZ(String level, String petElfInfo, boolean z, Function1 function1) {
        boolean z2;
        Drawable drawableLIZJ;
        int i;
        Intrinsics.checkNotNullParameter(level, "level");
        Intrinsics.checkNotNullParameter(petElfInfo, "petElfInfo");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("zyh 加载火花 level ");
        sb.append(level);
        sb.append(" petElfInfo");
        sb.append(petElfInfo);
        IMLog.LIZ(StringBuilderCache.release(sb));
        Drawable drawableLIZLLL = LIZLLL(level, petElfInfo);
        if (drawableLIZLLL != null) {
            function1.invoke(drawableLIZLLL);
            return;
        }
        String key = C20553215Nv.LIZIZ.LJJ(level, StreakState.LIGHT_DOWN);
        if (key == null) {
            key = ContinueChatIconSetting.LIZ(level);
        }
        if (key != null && key.length() != 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        Resources resources = null;
        if (z2) {
            IMModuleTag iMModuleTag = IMModuleTag.STREAK;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("url isNullOrEmpty default red fire level=");
            sb2.append(level);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb2), null);
            if (LJI(level)) {
                i = R.drawable.im_ic_red_fire;
            } else {
                i = R.drawable.im_ic_disable_fire;
            }
            function1.invoke(ContextCompat.getDrawable(C1740710vI2.LIZJ(), i));
            return;
        }
        if (!Fresco.hasBeenInitialized()) {
            IMLog.LIZJ("fresco has not been initialized!");
            Drawable drawableLIZJ2 = LIZJ(level);
            if (drawableLIZJ2 != null) {
                function1.invoke(drawableLIZJ2);
                return;
            }
            return;
        }
        if (z && (drawableLIZJ = LIZJ(level)) != null) {
            function1.invoke(drawableLIZJ);
        }
        Intrinsics.checkNotNullParameter(key, "key");
        C1866600yZ5 c1866600yZ5 = C1866600yZ5.LIZ;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("file://");
        sb3.append(key);
        String key2 = StringBuilderCache.release(sb3);
        c1866600yZ5.getClass();
        Intrinsics.checkNotNullParameter(key2, "key");
        ConcurrentMap<String, WeakReference<CloseableReference<CloseableImage>>> concurrentMap = C1866600yZ5.LIZIZ;
        WeakReference<CloseableReference<CloseableImage>> weakReference = concurrentMap.get(key2);
        if (weakReference != null) {
            CloseableReference<CloseableImage> closeableReference = weakReference.get();
            if (closeableReference != null && !closeableReference.mIsClosed) {
                CloseableImage closeableImage = closeableReference.get();
                if (closeableImage != null && !closeableImage.isClosed() && (closeableImage instanceof CloseableStaticBitmap)) {
                    Bitmap underlyingBitmap = ((CloseableBitmap) closeableImage).getUnderlyingBitmap();
                    if (!underlyingBitmap.isRecycled() && !underlyingBitmap.isRecycled()) {
                        Application application = C440190H7u.LIZ;
                        if (application != null) {
                            resources = application.getResources();
                        }
                        function1.invoke(new C1620740sAX(resources, underlyingBitmap, closeableReference));
                        return;
                    }
                }
            } else {
                concurrentMap.remove(key2);
            }
        }
        ImTask.callInBackground("BaseContinuesChatIconHandler_getDrawableByLevelNew", new ACallableS9S2100000_36(function1, level, key, 0));
    }

    public static void LJII(Context context, final SpannableString spannableString, String str, final String str2, final int i, final int i2, final WeakReference weakReference) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(spannableString, "spannableString");
        if (str == null || str2 == null) {
            return;
        }
        LIZ(str, "", true, new Function1<Drawable, Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.relations.ChatMilestoneUIManager$replaceWithDrawable$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Drawable drawable) {
                TextView textView;
                Drawable drawable2 = drawable;
                if (drawable2 != null) {
                    SpannableString spannableString2 = spannableString;
                    String str3 = str2;
                    WeakReference<TextView> weakReference2 = weakReference;
                    int i3 = i;
                    int i4 = i2;
                    Matcher matcherLJ = ChatMilestoneUIManager.LJ(spannableString2, str3);
                    if (matcherLJ != null) {
                        while (matcherLJ.find()) {
                            int iStart = matcherLJ.start();
                            int iEnd = matcherLJ.end();
                            if (iEnd <= spannableString2.length()) {
                                drawable2.setBounds(0, 0, drawable2.getMinimumWidth(), drawable2.getMinimumHeight());
                                CenterImageSpan centerImageSpan = new CenterImageSpan(drawable2);
                                centerImageSpan.LIZ(i3, i4);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString2, centerImageSpan, iStart, iEnd, 17);
                                if (weakReference2 != null && (textView = weakReference2.get()) != null) {
                                    textView.setText(spannableString2);
                                }
                            }
                        }
                    }
                }
                return Unit.INSTANCE;
            }
        });
    }
}
