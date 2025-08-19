package com.ss.android.ugc.aweme.emoji.emoticonpanel.page.self;

import X.C0IF5;
import X.C1734850v8a;
import X.C1740710vI2;
import X.C1741500vJJ;
import X.C1741820vJp;
import X.C1744390vNy;
import Y.AConsumerS121S0100000_34;
import Y.AContinuationS679S0100000_34;
import Y.AFunctionS466S0100000_34;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.DigestUtils;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.common.utility.io.FileUtils;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.page.self.SelfEmojiDataOperationHelper;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.page.self.SelfEmojiDataRepository;
import com.ss.android.ugc.aweme.emoji.mob.EmojiBusinessMobHelper;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.emoji.model.XEmoji;
import com.ss.android.ugc.aweme.emoji.utils.EmojiApi;
import com.ss.android.ugc.aweme.emoji.utils.EmojiApiUtil;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.io.InputStream;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS15S1210000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes29.dex */
public final class SelfEmojiDataOperationHelper {
    public static final /* synthetic */ int LIZ = 0;

    public static Context LJFF() {
        Activity activityLJ = C1740710vI2.LJ();
        if (activityLJ == null) {
            return C1740710vI2.LIZJ();
        }
        return activityLJ;
    }

    public static void LIZ(Runnable runnable) {
        Context contextLJFF = LJFF();
        if (!NetworkUtils.isNetworkAvailable(contextLJFF)) {
            DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, contextLJFF, contextLJFF.getString(R.string.__res_0x7f112af5), null, null, 0, false, null, false, 252, null);
        } else if (SelfEmojiDataRepository.a.LJII()) {
            DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, contextLJFF, contextLJFF.getString(R.string.__res_0x7f112ae8), null, null, 0, false, null, false, 252, null);
        } else {
            runnable.run();
        }
    }

    public static String LIZLLL(String str) {
        String strLIZIZ;
        InputStream inputStreamOpenInputStream;
        MessageDigest messageDigest;
        if (str != null) {
            if (C1744390vNy.LIZ(str)) {
                String strMd5Hex = DigestUtils.md5Hex(new File(str));
                Intrinsics.checkNotNull(strMd5Hex);
                return strMd5Hex;
            }
            try {
                inputStreamOpenInputStream = C1740710vI2.LIZJ().getContentResolver().openInputStream(Uri.parse(str));
                messageDigest = MessageDigest.getInstance("MD5");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.em.ut.fil16", "mdhex", "java/lang/Exception", ProfileManager.VERSION);
            }
            if (messageDigest != null) {
                byte[] bArr = new byte[8192];
                if (inputStreamOpenInputStream != null) {
                    while (true) {
                        int i = inputStreamOpenInputStream.read(bArr, 0, 8192);
                        if (i <= 0) {
                            break;
                        }
                        messageDigest.update(bArr, 0, i);
                    }
                    inputStreamOpenInputStream.close();
                }
                strLIZIZ = C1744390vNy.LIZIZ(messageDigest.digest());
            } else {
                strLIZIZ = null;
            }
            if (strLIZIZ != null) {
                return strLIZIZ;
            }
            return "";
        }
        return "";
    }

    public static String LJ(Emoji... emojiArr) {
        StringBuilder sb = new StringBuilder();
        for (Emoji emoji : emojiArr) {
            long id = emoji.getId();
            if (id <= 0) {
                SelfEmojiDataRepository selfEmojiDataRepository = SelfEmojiDataRepository.a;
                List listLIZLLL = SelfEmojiDataRepository.LIZLLL(true);
                if (emoji instanceof XEmoji) {
                    Iterator it = ((ArrayList) listLIZLLL).iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Emoji emoji2 = (Emoji) it.next();
                        if (Intrinsics.areEqual(emoji, emoji2)) {
                            id = emoji2.getId();
                            break;
                        }
                    }
                } else {
                    ArrayList arrayList = (ArrayList) listLIZLLL;
                    int iIndexOf = arrayList.indexOf(emoji);
                    if (iIndexOf >= 0 && iIndexOf < arrayList.size()) {
                        id = ((Emoji) arrayList.get(iIndexOf)).getId();
                    }
                }
            }
            if (id > 0) {
                sb.append(id);
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        int iLastIndexOf$default = StringsKt__StringsKt.lastIndexOf$default((CharSequence) string, Constants.ACCEPT_TIME_SEPARATOR_SP, 0, false, 6, (Object) null);
        if (iLastIndexOf$default >= 0) {
            String strSubstring = string.substring(0, iLastIndexOf$default);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return strSubstring;
        }
        return string;
    }

    public static void LIZJ(Emoji emoji, String str) {
        if (str == null) {
            return;
        }
        if (C1744390vNy.LIZ(str)) {
            FileUtils.copyFile(str, C1734850v8a.LIZLLL(), C1734850v8a.LIZ(emoji));
            FileUtils.copyFile(str, C1734850v8a.LJ(), C1734850v8a.LJFF(emoji));
            return;
        }
        String strLIZLLL = C1734850v8a.LIZLLL();
        Intrinsics.checkNotNullExpressionValue(strLIZLLL, "getSelfEmojiLocalFullDir(...)");
        String strLIZ = C1734850v8a.LIZ(emoji);
        Intrinsics.checkNotNullExpressionValue(strLIZ, "getAnimateFileName(...)");
        C0IF5.LIZ(str, strLIZLLL, strLIZ);
        String strLJ = C1734850v8a.LJ();
        Intrinsics.checkNotNullExpressionValue(strLJ, "getSelfEmojiLocalThumbnailDir(...)");
        String strLJFF = C1734850v8a.LJFF(emoji);
        Intrinsics.checkNotNullExpressionValue(strLJFF, "getStaticFileName(...)");
        C0IF5.LIZ(str, strLJ, strLJFF);
    }

    public static void LJII(Observable observable, String str, boolean z, Map map) {
        C1741500vJJ c1741500vJJ = new C1741500vJJ();
        IMLog.i("rxCollectEmoji start");
        c1741500vJJ.LIZJ();
        observable.subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).map(new AFunctionS466S0100000_34(new ALambdaS918S0100000_34(c1741500vJJ, 14), 1)).subscribe(new AConsumerS121S0100000_34(new ALambdaS15S1210000_34(c1741500vJJ, (C1741500vJJ) str, (String) z, (boolean) map, (Map<String, String>) 0), 9), new AConsumerS121S0100000_34(new ALambdaS15S1210000_34(str, (String) z, (boolean) map, (Map<String, String>) c1741500vJJ, (C1741500vJJ) 1), 9));
    }

    public static void LIZIZ(C1741820vJp c1741820vJp, String str, boolean z, Map map) {
        String string;
        Context contextLJFF = LJFF();
        if (c1741820vJp.LIZ) {
            LJI("success", str, map, true, z);
            String string2 = contextLJFF.getString(R.string.__res_0x7f112ab2);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
            if (!TextUtils.isEmpty(c1741820vJp.LIZJ)) {
                string2 = c1741820vJp.LIZJ;
            }
            DuxToastV2.makeShowSystemToast$default(duxToastV2, contextLJFF, string2, null, null, 0, false, null, false, 252, null);
            return;
        }
        if (!TextUtils.isEmpty(c1741820vJp.LIZJ)) {
            string = c1741820vJp.LIZJ;
        } else {
            int i = c1741820vJp.LJ;
            if (i == 7279) {
                LJI("upper_limit_fail", str, map, true, z);
                string = contextLJFF.getString(R.string.__res_0x7f112ae8);
            } else if (i == 7280) {
                string = contextLJFF.getString(R.string.__res_0x7f112ab7);
            } else if (i == 7281) {
                LJI("other_fail", str, map, true, z);
                string = contextLJFF.getString(R.string.__res_0x7f112af8);
            } else {
                LJI("other_fail", str, map, true, z);
                string = contextLJFF.getString(R.string.__res_0x7f112af5);
            }
        }
        DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, contextLJFF, string, null, null, 0, false, null, false, 252, null);
    }

    public static void LJI(String str, String str2, Map map, boolean z, boolean z2) {
        Map map2;
        String str3;
        if (map == null || (map2 = MapsKt__MapsKt.toMutableMap(map)) == null) {
            map2 = new HashMap();
        }
        if (str2 != null && str2.length() > 0) {
            map2.put("enter_from", str2);
        }
        if (map != null) {
            str3 = (String) map.get("conversation_id");
        } else {
            str3 = null;
        }
        Lazy lazy = EmojiBusinessMobHelper.LIZ;
        EmojiBusinessMobHelper.LJIJ(str3, str, map2, z2, z);
    }

    public static boolean LJIIIIZZ(final boolean z, final boolean z2, final String str, final Map map, Emoji... emojis) {
        Intrinsics.checkNotNullParameter(emojis, "emojis");
        IMLog.i("toTopEmojiAsync start");
        final C1741500vJJ c1741500vJJ = new C1741500vJJ();
        final Context contextLJFF = LJFF();
        if (!NetworkUtils.isNetworkAvailable(contextLJFF)) {
            DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, contextLJFF, contextLJFF.getString(R.string.__res_0x7f112af5), null, null, 0, false, null, false, 252, null);
            return false;
        }
        String strLJ = LJ((Emoji[]) Arrays.copyOf(emojis, emojis.length));
        if (TextUtils.isEmpty(strLJ)) {
            return false;
        }
        c1741500vJJ.LIZJ();
        EmojiApi emojiApi = EmojiApiUtil.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append(strLJ);
        sb.append(']');
        emojiApi.topEmoji(StringBuilderCache.release(sb)).continueWith(new AContinuationS679S0100000_34(c1741500vJJ, 10), Task.BACKGROUND_EXECUTOR).continueWith((Continuation<TContinuationResult, TContinuationResult>) new Continuation() { // from class: X.0vJI
            @Override // bolts.Continuation
            public final Object then(Task task) {
                String string;
                String str2;
                String string2;
                Intrinsics.checkNotNullParameter(task, "task");
                C1741820vJp c1741820vJp = (C1741820vJp) task.getResult();
                if (c1741820vJp == null) {
                    c1741820vJp = new C1741820vJp();
                }
                if (c1741820vJp.LIZ) {
                    if (z2) {
                        DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
                        Context context = contextLJFF;
                        if (TextUtils.isEmpty(c1741820vJp.LIZJ)) {
                            string2 = contextLJFF.getString(R.string.__res_0x7f112ab7);
                        } else {
                            string2 = c1741820vJp.LIZJ;
                        }
                        DuxToastV2.makeShowSystemToast$default(duxToastV2, context, string2, null, null, 0, false, null, false, 252, null);
                    }
                    str2 = "success";
                } else {
                    DuxToastV2 duxToastV22 = DuxToastV2.INSTANCE;
                    Context context2 = contextLJFF;
                    if (TextUtils.isEmpty(c1741820vJp.LIZJ)) {
                        string = contextLJFF.getString(R.string.__res_0x7f112af5);
                    } else {
                        string = c1741820vJp.LIZJ;
                    }
                    DuxToastV2.makeShowSystemToast$default(duxToastV22, context2, string, null, null, 0, false, null, false, 252, null);
                    SelfEmojiDataRepository selfEmojiDataRepository = SelfEmojiDataRepository.a;
                    List emojiList = CollectionsKt__CollectionsKt.emptyList();
                    String str3 = c1741820vJp.LIZJ;
                    Intrinsics.checkNotNullParameter(emojiList, "emojiList");
                    ThreadUtils.LIZIZ(new RunnableC1741540vJN(2, str3, emojiList, false));
                    str2 = "other_fail";
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("toTopEmojiAsync result = ");
                sb2.append(c1741820vJp.LIZ);
                IMLog.i(StringBuilderCache.release(sb2));
                SelfEmojiDataOperationHelper.LJI(str2, str, map, false, z);
                c1741500vJJ.LIZIZ("self_top_emoji", c1741820vJp.LIZJ, c1741820vJp.LIZ);
                return null;
            }
        }, Task.UI_THREAD_EXECUTOR);
        return true;
    }
}
