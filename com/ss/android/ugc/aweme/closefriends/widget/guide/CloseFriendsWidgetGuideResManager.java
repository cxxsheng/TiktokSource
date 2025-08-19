package com.ss.android.ugc.aweme.closefriends.widget.guide;

import X.C1119880f8h;
import X.C1120000f8t;
import android.util.SparseArray;
import com.bytedance.geckox.GeckoClient;
import com.bytedance.geckox.GeckoClientManager;
import com.bytedance.geckox.OptionCheckUpdateParams;
import com.bytedance.geckox.model.CheckRequestBodyModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.utils.GeckoUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class CloseFriendsWidgetGuideResManager {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(182));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(181));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(183));

    public static void LIZLLL() {
        Lazy lazy = LIZ;
        if (GeckoUtils.checkIsExists((String) lazy.getValue())) {
            return;
        }
        OptionCheckUpdateParams optionCheckUpdateParams = new OptionCheckUpdateParams();
        optionCheckUpdateParams.setLazyUpdate(true);
        GeckoClientManager geckoClientManager = GeckoClientManager.INSTANCE;
        Lazy lazy2 = LIZIZ;
        GeckoClient geckoClientFromRegister = geckoClientManager.getGeckoClientFromRegister((String) lazy2.getValue());
        if (geckoClientFromRegister == null) {
            return;
        }
        HashMap map = new HashMap();
        ArrayList arrayList = new ArrayList();
        arrayList.add(new CheckRequestBodyModel.TargetChannel((String) lazy.getValue()));
        map.put(lazy2.getValue(), arrayList);
        geckoClientFromRegister.checkUpdateMulti((String) null, map, optionCheckUpdateParams);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0073  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C1120000f8t LIZ() {
        /*
            Method dump skipped, instructions count: 359
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.closefriends.widget.guide.CloseFriendsWidgetGuideResManager.LIZ():X.0f8t");
    }

    public static String LIZIZ(C1120000f8t floatGuideVideoModel) {
        Intrinsics.checkNotNullParameter(floatGuideVideoModel, "floatGuideVideoModel");
        Lazy lazy = LIZ;
        if (GeckoUtils.checkIsExists((String) lazy.getValue())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(" getGuideVideoUriByIndex = ");
            sb.append(floatGuideVideoModel.LJ());
            sb.append(" from gecko");
            C1119880f8h.LIZ("CloseFriendsWidgetGuideResManager", StringBuilderCache.release(sb), null);
            File file = new File(GeckoUtils.getChannelPath((String) LIZIZ.getValue(), (String) lazy.getValue()), floatGuideVideoModel.LJ());
            if (file.exists()) {
                String absolutePath = file.getAbsolutePath();
                Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                return absolutePath;
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("CloseFriendsWidgetGuideResManager getGuideVideoUriByIndex = ");
        sb2.append(floatGuideVideoModel.LJ());
        sb2.append(" no gecko");
        C1119880f8h.LIZIZ(StringBuilderCache.release(sb2));
        String strLJFF = floatGuideVideoModel.LJFF();
        if (strLJFF == null) {
            return "";
        }
        return strLJFF;
    }

    public static String LIZJ(int i) {
        if (GeckoUtils.checkIsExists("familiar_close_friends_guide_video_v2")) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(" getGuideVideoUriByIndex = ");
            sb.append(i);
            sb.append(" from gecko");
            C1119880f8h.LIZ("CloseFriendsWidgetGuideResManager", StringBuilderCache.release(sb), null);
            String channelPath = GeckoUtils.getChannelPath((String) LIZIZ.getValue(), "familiar_close_friends_guide_video_v2");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("close_friends_widget_guide_v2_");
            sb2.append(i);
            sb2.append(".mp4");
            File file = new File(channelPath, StringBuilderCache.release(sb2));
            if (file.exists()) {
                String absolutePath = file.getAbsolutePath();
                Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                return absolutePath;
            }
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("CloseFriendsWidgetGuideResManager getGuideVideoUriByIndex = ");
        sb3.append(i);
        sb3.append(" no gecko");
        C1119880f8h.LIZIZ(StringBuilderCache.release(sb3));
        String str = (String) ((SparseArray) LIZJ.getValue()).get(i - 1);
        if (str == null) {
            return "";
        }
        return str;
    }
}
