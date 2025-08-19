package com.ss.android.ugc.aweme.emoji.service;

import X.AbstractC1359205Dn;
import X.AbstractC1743300vMD;
import X.C0LKU;
import X.C1095040eUd;
import X.C1358905Dk;
import X.C1720340ulB;
import X.C1734930v8i;
import X.C1737250vCS;
import X.C1737470vCo;
import X.C1737480vCp;
import X.C1739540vG9;
import X.C1739920vGl;
import X.C1740480vHf;
import X.C1740780vI9;
import X.C1740800vIB;
import X.C1740930vIO;
import X.C1740940vIP;
import X.C1741000vIV;
import X.C1741110vIg;
import X.C1741630vJW;
import X.C1742360vKh;
import X.C1743150vLy;
import X.C1744390vNy;
import X.C1752560vb9;
import X.C1752580vbB;
import X.C1752590vbC;
import X.C1883600z0V;
import X.C1887140z6D;
import X.C2177331A3c;
import X.C2259671DPu;
import X.C374270Ef8;
import X.C390301Ww;
import X.C806502yi;
import X.InterfaceC1740570vHo;
import Y.ACallableS421S0100000_34;
import Y.AConsumerS121S0100000_34;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.common.collect.HashBiMap;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.emoji.base.BaseEmoji;
import com.ss.android.ugc.aweme.emoji.base.IBaseEmojiView;
import com.ss.android.ugc.aweme.emoji.bean.WordCheckResponse;
import com.ss.android.ugc.aweme.emoji.clonex.CloneXEmojiManager;
import com.ss.android.ugc.aweme.emoji.clonex.model.CloneXEmojiRawData;
import com.ss.android.ugc.aweme.emoji.emojichoose.EmojiChooseParams;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.page.audioemoji.AudioEmojiSource;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.pop.PopHelper;
import com.ss.android.ugc.aweme.emoji.interactive.InteractiveResourceLoader;
import com.ss.android.ugc.aweme.emoji.interactive.SpecialResourceLoader;
import com.ss.android.ugc.aweme.emoji.interfaces.IEmojiChoosePanel;
import com.ss.android.ugc.aweme.emoji.interfaces.ISmallEmojiAdapter;
import com.ss.android.ugc.aweme.emoji.lastedemoji.SmallEmojiServiceImpl;
import com.ss.android.ugc.aweme.emoji.model.AudioEmoji;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.emoji.similaremoji.EmojiDetailDialogNew;
import com.ss.android.ugc.aweme.emoji.similaremoji.EmojiDetailParams;
import com.ss.android.ugc.aweme.emoji.smallemoji.hades.HadesEmojiResManager;
import com.ss.android.ugc.aweme.emoji.smallemoji.online.OnlineSmallEmojiResManager;
import com.ss.android.ugc.aweme.emoji.smallemoji.utils.EmojiResHelper;
import com.ss.android.ugc.aweme.emoji.smallemoji.utils.TcEmojiHelper;
import com.ss.android.ugc.aweme.emoji.utils.EmojiApiUtil;
import com.ss.android.ugc.aweme.emoji.utils.EmojiViewHelper;
import com.ss.android.ugc.aweme.emoji.utils.LoadParams;
import com.ss.android.ugc.aweme.emoji.utils.VipListHelper;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import java.util.regex.Matcher;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.flow.MutableStateFlow;

/* loaded from: classes29.dex */
public final class EmojiServiceImpl implements IEmojiService {
    public static volatile EmojiServiceImpl LIZ;

    public static EmojiServiceImpl LJJJJIZL() {
        if (LIZ == null) {
            synchronized (EmojiServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new EmojiServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.emoji.service.IEmojiService
    public final void LJII() {
    }

    @Override // com.ss.android.ugc.aweme.emoji.service.IEmojiService
    public final void LJJII() {
    }

    @Override // com.ss.android.ugc.aweme.emoji.service.IEmojiService
    public final void LIZIZ() {
    }

    @Override // com.ss.android.ugc.aweme.emoji.service.IEmojiService
    public final void LIZLLL() {
    }

    @Override // com.ss.android.ugc.aweme.emoji.service.IEmojiService
    public final void LJI() {
    }

    @Override // com.ss.android.ugc.aweme.emoji.service.IEmojiService
    public final void LJIILJJIL() {
    }

    @Override // com.ss.android.ugc.aweme.emoji.service.IEmojiService
    public final void LJIILL() {
    }

    @Override // com.ss.android.ugc.aweme.emoji.service.IEmojiService
    public final void LJIILLIIL() {
    }

    @Override // com.ss.android.ugc.aweme.emoji.service.IEmojiService
    public final void LJJIFFI() {
        C1887140z6D c1887140z6D = C1887140z6D.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.emoji.service.IEmojiService
    public final void LJJIIZI() {
        VipListHelper.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.emoji.service.IEmojiService
    public final void LJJIJ() {
    }

    @Override // com.ss.android.ugc.aweme.emoji.service.IEmojiService
    public final void LJJIL() {
    }

    @Override // com.ss.android.ugc.aweme.emoji.service.IEmojiService
    public final C1741000vIV ee() {
        return C1741000vIV.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.emoji.service.IEmojiService
    public final ISmallEmojiService getSmallService() {
        return SmallEmojiServiceImpl.INSTANCE;
    }

    @Override // com.ss.android.ugc.aweme.emoji.service.IEmojiService
    public final boolean LJIJ() {
        ReentrantReadWriteLock reentrantReadWriteLock = C1741630vJW.LIZ;
        return C1741630vJW.LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.emoji.service.IEmojiService
    public final List<C1720340ulB> LJJIJLIJ() {
        return HadesEmojiResManager.LJII();
    }

    @Override // com.ss.android.ugc.aweme.emoji.service.IEmojiService
    public final HashBiMap<String, String> LJJJIL() {
        OnlineSmallEmojiResManager onlineSmallEmojiResManager = OnlineSmallEmojiResManager.LJIILIIL;
        return OnlineSmallEmojiResManager.LJIILIIL.LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.emoji.service.IEmojiService
    public final List<String> LJIJJ() {
        List<String> listLIZJ = C1739920vGl.LIZ().LIZJ();
        Intrinsics.checkNotNullExpressionValue(listLIZJ, "getRecentSystemSmallEmojis(...)");
        return listLIZJ;
    }

    @Override // com.ss.android.ugc.aweme.emoji.service.IEmojiService
    public final boolean LJJJI() {
        OnlineSmallEmojiResManager onlineSmallEmojiResManager = OnlineSmallEmojiResManager.LJIILIIL;
        return OnlineSmallEmojiResManager.LJIILIIL.LJIIIIZZ();
    }

    @Override // com.ss.android.ugc.aweme.emoji.service.IEmojiService
    public final ISmallEmojiAdapter getSmartAdapter() {
        EmojiResHelper.Companion.getClass();
        return EmojiResHelper.Companion.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.emoji.service.IEmojiService
    public final boolean isPad() {
        return PlatformAbility.LIZIZ.getPad().isPad();
    }

    public static IEmojiService LJJJJI() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IEmojiService.class, false);
        if (serviceFromMap != null) {
            return (IEmojiService) serviceFromMap;
        }
        return LJJJJIZL();
    }

    @Override // com.ss.android.ugc.aweme.emoji.service.IEmojiService
    public final List<AudioEmoji> LJIIJJI() {
        MutableStateFlow<C374270Ef8> mutableStateFlow = AudioEmojiSource.LJFF;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(AudioEmojiSource.LJI);
        sb.append((Object) C1740940vIP.LIZJ());
        return C2177331A3c.LIZJ(AudioEmoji.class, StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.emoji.service.IEmojiService
    public final LinkedHashMap<String, String> LJIIL() {
        LinkedHashMap<String, String> linkedHashMap;
        OnlineSmallEmojiResManager onlineSmallEmojiResManager = OnlineSmallEmojiResManager.LJIILIIL;
        OnlineSmallEmojiResManager onlineSmallEmojiResManager2 = OnlineSmallEmojiResManager.LJIILIIL;
        synchronized (onlineSmallEmojiResManager2) {
            linkedHashMap = new LinkedHashMap<>(onlineSmallEmojiResManager2.LJI());
        }
        return linkedHashMap;
    }

    @Override // com.ss.android.ugc.aweme.emoji.service.IEmojiService
    public final List<String> LJIIZILJ() {
        C1739920vGl c1739920vGlLIZ = C1739920vGl.LIZ();
        c1739920vGlLIZ.getClass();
        try {
            return C1742360vKh.LIZIZ(String[].class, c1739920vGlLIZ.LIZ.getString("key_gif_search_deploy_words", ""));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.em.ut.bus", "ggifseadep3wor1", "java/lang/Exception", ProfileManager.VERSION);
            IMLog.e("getGifSearchHotWords error:", e);
            return new ArrayList();
        }
    }

    @Override // com.ss.android.ugc.aweme.emoji.service.IEmojiService
    public final List<String> LJJIII() {
        C1739920vGl c1739920vGlLIZ = C1739920vGl.LIZ();
        c1739920vGlLIZ.getClass();
        try {
            return C1742360vKh.LIZIZ(String[].class, c1739920vGlLIZ.LIZ.getString("key_gif_search_hot_words", ""));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.em.ut.bus", "ggifseahotwor1", "java/lang/Exception", ProfileManager.VERSION);
            IMLog.e("getGifSearchHotWords error:", e);
            return new ArrayList();
        }
    }

    @Override // com.ss.android.ugc.aweme.emoji.service.IEmojiService
    public final void LJIIIIZZ() {
        CloneXEmojiManager.a.getClass();
        if (C1739540vG9.LIZ && C1739540vG9.LIZIZ && C1734930v8i.LIZ() && System.currentTimeMillis() - C1739920vGl.LIZ().LIZ.getLong("key_clone_x_emoji_tab_icon_req_time", -1L) > C0LKU.LIZ().LJFF() * 1000) {
            final C1740930vIO c1740930vIO = CloneXEmojiManager.l;
            new AbstractC1743300vMD<CloneXEmojiRawData>(c1740930vIO) { // from class: X.0vM5
                @Override // X.AbstractC1743300vMD
                public final void LIZIZ() {
                    C1739920vGl c1739920vGlLIZ = C1739920vGl.LIZ();
                    c1739920vGlLIZ.LIZ.edit().putLong("key_clone_x_emoji_tab_icon_req_time", System.currentTimeMillis()).apply();
                    EmojiApiUtil.LIZ.getActionBarCloneXEmojis("", "", Boolean.TRUE).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS121S0100000_34(new ALambdaS918S0100000_34(this, 11), 6), new AConsumerS121S0100000_34(new ALambdaS918S0100000_34(this, 12), 6));
                }

                @Override // X.AbstractC1743300vMD
                public final void LIZ(CloneXEmojiRawData data) {
                    Intrinsics.checkNotNullParameter(data, "data");
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(c1740930vIO);
                    Intrinsics.checkNotNullParameter(c1740930vIO, "dataProvider");
                }
            }.LIZIZ();
        }
    }

    @Override // com.ss.android.ugc.aweme.emoji.service.IEmojiService
    public final boolean LJIILIIL(String str) {
        return C1744390vNy.LIZ(str);
    }

    @Override // com.ss.android.ugc.aweme.emoji.service.IEmojiService
    public final void LJJI(String str) {
        C1741000vIV.LIZIZ.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.emoji.service.IEmojiService
    public final Bitmap LIZ(String str) {
        OnlineSmallEmojiResManager onlineSmallEmojiResManager = OnlineSmallEmojiResManager.LJIILIIL;
        return OnlineSmallEmojiResManager.LJIILIIL.LJIIIZ(str);
    }

    @Override // com.ss.android.ugc.aweme.emoji.service.IEmojiService
    public final C1752580vbB LJFF(C1752590vbC params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return C1752560vb9.LIZ(params);
    }

    @Override // com.ss.android.ugc.aweme.emoji.service.IEmojiService
    public final boolean LJIIJ(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        return C1752560vb9.LIZIZ(scene);
    }

    @Override // com.ss.android.ugc.aweme.emoji.service.IEmojiService
    public final void LJIJI(LoadParams loadParams) {
        Intrinsics.checkNotNullParameter(loadParams, "loadParams");
        C1883600z0V.LIZLLL(loadParams);
    }

    @Override // com.ss.android.ugc.aweme.emoji.service.IEmojiService
    public final String LJJIIJ(String authorSecId) {
        Intrinsics.checkNotNullParameter(authorSecId, "authorSecId");
        return C1740800vIB.LJ(authorSecId);
    }

    @Override // com.ss.android.ugc.aweme.emoji.service.IEmojiService
    public final List<BaseEmoji> LJJIIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return EmojiResHelper.Companion.loadAilabEmoji(context);
    }

    @Override // com.ss.android.ugc.aweme.emoji.service.IEmojiService
    public final PopHelper LJJIJIL(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new PopHelper(context);
    }

    @Override // com.ss.android.ugc.aweme.emoji.service.IEmojiService
    public final void LJJJJ(Emoji emoji) {
        boolean z = C1741110vIg.LJIIIZ;
        Task.call(new ACallableS421S0100000_34(emoji, 7), Task.BACKGROUND_EXECUTOR);
    }

    @Override // com.ss.android.ugc.aweme.emoji.service.IEmojiService
    public final void showEmojiDetailDialog(EmojiDetailParams param) {
        Intrinsics.checkNotNullParameter(param, "param");
        EmojiDetailDialogNew.Companion.getClass();
        EmojiDetailDialogNew.Companion.LIZ(param);
    }

    @Override // com.ss.android.ugc.aweme.emoji.service.IEmojiService
    public final Observable LJJIZ(String keyword) {
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        Observable<WordCheckResponse> observableDirtyWordCheck = EmojiApiUtil.LIZ.dirtyWordCheck(keyword, "danmaku_emoji");
        Intrinsics.checkNotNullExpressionValue(observableDirtyWordCheck, "dirtyWordCheck(...)");
        return observableDirtyWordCheck;
    }

    @Override // com.ss.android.ugc.aweme.emoji.service.IEmojiService
    public final void LJJJ(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        Iterator it = ((ArrayList) C1095040eUd.LIZ).iterator();
        while (it.hasNext()) {
            ((InterfaceC1740570vHo) it.next()).LIZ(newConfig);
        }
    }

    @Override // com.ss.android.ugc.aweme.emoji.service.IEmojiService
    public final Observable<C806502yi> uploadEmoji(C390301Ww emojiUploadRequestBody) {
        Intrinsics.checkNotNullParameter(emojiUploadRequestBody, "emojiUploadRequestBody");
        Observable<C806502yi> observableUploadEmoji = EmojiApiUtil.LIZ.uploadEmoji(emojiUploadRequestBody);
        Intrinsics.checkNotNullExpressionValue(observableUploadEmoji, "uploadEmoji(...)");
        return observableUploadEmoji;
    }

    @Override // com.ss.android.ugc.aweme.emoji.service.IEmojiService
    public final void LJIIIZ(Function1<? super List<? extends Emoji>, Unit> dataCallback) {
        Intrinsics.checkNotNullParameter(dataCallback, "dataCallback");
        ALambdaS918S0100000_34 aLambdaS918S0100000_34 = new ALambdaS918S0100000_34(dataCallback, (Function1<? super List<? extends Emoji>, Unit>) 18);
        ArrayList arrayList = (ArrayList) C1740480vHf.LIZ;
        if (!arrayList.isEmpty()) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.addAll(arrayList);
            aLambdaS918S0100000_34.invoke(arrayList2);
            return;
        }
        Task.callInBackground(new ACallableS421S0100000_34(aLambdaS918S0100000_34, 53));
    }

    @Override // com.ss.android.ugc.aweme.emoji.service.IEmojiService
    public final void preloadResources(boolean z) {
        if (!C1740940vIP.LJ()) {
            return;
        }
        if (z && C1737250vCS.LIZJ) {
            IMLog.i("preloadResources start");
            InteractiveResourceLoader interactiveResourceLoader = C1737250vCS.LIZ;
            interactiveResourceLoader.getClass();
            Task.callInBackground(new ACallableS421S0100000_34(interactiveResourceLoader, 11));
            SpecialResourceLoader specialResourceLoader = C1737250vCS.LIZIZ;
            specialResourceLoader.getClass();
            Task.callInBackground(new ACallableS421S0100000_34(specialResourceLoader, 13));
        }
        new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.emoji.service.EmojiServiceImpl$preloadResources$provider$1
            @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
            public final int triggerType() {
                return 1;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.emoji.service.IEmojiService
    public final LinkedHashMap<String, Integer> LJ(CharSequence charSequence) {
        int iValueOf;
        EmojiResHelper.Companion.getClass();
        EmojiResHelper emojiResHelperLIZ = EmojiResHelper.Companion.LIZ();
        emojiResHelperLIZ.getClass();
        LinkedHashMap<String, Integer> linkedHashMap = new LinkedHashMap<>();
        if (!TextUtils.isEmpty(charSequence)) {
            try {
                Matcher matcher = EmojiViewHelper.LIZ.matcher(charSequence);
                while (matcher.find()) {
                    String strGroup = matcher.group();
                    if (emojiResHelperLIZ.isValidEmojiText(strGroup)) {
                        Integer num = linkedHashMap.get(strGroup);
                        if (num != null && num.intValue() > 0) {
                            iValueOf = Integer.valueOf(num.intValue() + 1);
                        } else {
                            iValueOf = 1;
                        }
                        linkedHashMap.put(strGroup, iValueOf);
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.em.sma3.ut.emo6", "cal2emcou", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return linkedHashMap;
    }

    @Override // com.ss.android.ugc.aweme.emoji.service.IEmojiService
    public final SparseIntArray LJJIJIIJIL(CharSequence text) {
        boolean z;
        int i;
        boolean z2;
        boolean z3;
        int i2;
        boolean z4;
        Intrinsics.checkNotNullParameter(text, "text");
        Set<Character> set = C1743150vLy.LIZ;
        SparseIntArray sparseIntArray = new SparseIntArray();
        StringBuilder sb = new StringBuilder();
        int length = text.length();
        int i3 = -1;
        int i4 = 0;
        int i5 = -1;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        boolean z5 = false;
        long j = 0;
        while (i6 < length) {
            try {
                char cCharAt = text.charAt(i6);
                char cCharAt2 = text.charAt(i7);
                if (C1743150vLy.LIZJ(j, cCharAt)) {
                    if (i5 == i3) {
                        i8 = 0;
                        i7 = i6;
                    } else {
                        i7 = i5;
                    }
                    sb.append(cCharAt);
                    i8++;
                    j = (j << 16) | cCharAt;
                } else if (C1743150vLy.LIZIZ(j, cCharAt)) {
                    if (i5 == i3) {
                        i8 = 0;
                        i7 = i6;
                    } else {
                        i7 = i5;
                    }
                    sb.append(cCharAt);
                    i8++;
                    z5 = true;
                    j = 0;
                } else {
                    if (i6 > 0 && cCharAt == 8419 && ((cCharAt2 >= '0' && cCharAt2 <= '9') || cCharAt2 == '#' || cCharAt2 == '*')) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        i8 = (i6 - i7) + 1;
                        sb.append(cCharAt2);
                        sb.append(cCharAt);
                        z5 = true;
                    } else if (i5 != i3) {
                        sb.setLength(i4);
                        i7 = -1;
                        i8 = 0;
                    } else {
                        i7 = -1;
                    }
                }
                if (z5 && (i2 = i6 + 2) < length) {
                    int i9 = i6 + 1;
                    char cCharAt3 = text.charAt(i9);
                    char cCharAt4 = text.charAt(i2);
                    if (cCharAt3 == 55356 && cCharAt4 >= 57339 && cCharAt4 <= 57343) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (z4) {
                        sb.append(cCharAt3);
                        sb.append(cCharAt4);
                        i8 += 2;
                        i6 = i2;
                    } else if (C1743150vLy.LIZLLL(sb, cCharAt3)) {
                        do {
                            if (i9 < text.length()) {
                                sb.append(text.charAt(i9));
                            }
                            int i10 = i9 + 1;
                            if (i10 < text.length()) {
                                sb.append(text.charAt(i10));
                            }
                            i8 += 2;
                            i9 += 2;
                            if (i9 >= text.length()) {
                                break;
                            }
                        } while (text.charAt(i9) == 56128);
                        i6 = i9 - 1;
                    }
                }
                int i11 = i6;
                for (int i12 = 0; i12 < 2; i12++) {
                    int i13 = i11 + 1;
                    if (i13 >= length) {
                        break;
                    }
                    char cCharAt5 = text.charAt(i13);
                    if (cCharAt5 == 8205 && sb.length() > 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        sb.append(cCharAt5);
                        i8++;
                        z5 = false;
                    } else {
                        if (cCharAt5 == 65039) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (z3) {
                            i8++;
                        }
                    }
                    i11 = i13;
                }
                if (z5) {
                    if (i7 >= 0 && (i = i8 + i7) <= length) {
                        sparseIntArray.put(i7, i);
                    }
                    sb.setLength(0);
                    i8 = 0;
                    z5 = false;
                    i5 = -1;
                } else {
                    i5 = i7;
                }
                i7 = i6;
                i6 = i11 + 1;
                i4 = 0;
                i3 = -1;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.em.sys18.sys19", "gemran", "java/lang/Exception", ProfileManager.VERSION);
                IMLog.LIZJ("getEmojiRange" + e);
            }
        }
        return sparseIntArray;
    }

    @Override // com.ss.android.ugc.aweme.emoji.service.IEmojiService
    public final CharSequence LJIL(TextView textView, CharSequence charSequence) {
        return C1743150vLy.LJFF(textView, charSequence);
    }

    @Override // com.ss.android.ugc.aweme.emoji.service.IEmojiService
    public final Drawable tryGetTc21Emoji(Context context, String str) {
        return TcEmojiHelper.tryGetTc21Emoji(context, str);
    }

    @Override // com.ss.android.ugc.aweme.emoji.service.IEmojiService
    public final void LJJ(RemoteImageView view, C1720340ulB emoji) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(emoji, "emoji");
        HadesEmojiResManager.LIZ.LIZJ(view, emoji);
    }

    @Override // com.ss.android.ugc.aweme.emoji.service.IEmojiService
    public final void LJJIIJZLJL(C1737480vCp downloadInfo, String monitorTag) {
        Intrinsics.checkNotNullParameter(downloadInfo, "downloadInfo");
        Intrinsics.checkNotNullParameter(monitorTag, "monitorTag");
        C1737470vCo.LIZ(downloadInfo, monitorTag);
    }

    @Override // com.ss.android.ugc.aweme.emoji.service.IEmojiService
    public final void LJJIJL(List emojiList, boolean z) {
        Intrinsics.checkNotNullParameter(emojiList, "emojiList");
        MutableStateFlow<C374270Ef8> mutableStateFlow = AudioEmojiSource.LJFF;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start isRemoteData=");
        sb.append(true);
        sb.append(",isColdStartRequest=");
        sb.append(z);
        sb.append(",emojiList.size=");
        sb.append(Integer.valueOf(((ArrayList) emojiList).size()));
        IMLog.i(StringBuilderCache.release(sb));
        Task.callInBackground(new ACallableS421S0100000_34(emojiList, (List<AudioEmoji>) 6));
    }

    @Override // com.ss.android.ugc.aweme.emoji.service.IEmojiService
    public final boolean LIZJ(CharSequence charSequence, Map<String, Integer> emojiMaps) {
        String string;
        Intrinsics.checkNotNullParameter(emojiMaps, "emojiMaps");
        EmojiResHelper.Companion.getClass();
        EmojiResHelper.Companion.LIZ().getClass();
        if (charSequence != null && (string = charSequence.toString()) != null) {
            Iterator<T> it = emojiMaps.keySet().iterator();
            while (it.hasNext()) {
                string = StringsKt__StringsJVMKt.replace$default(string, (String) it.next(), "", false, 4, (Object) null);
            }
            if (string.length() == 0) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.emoji.service.IEmojiService
    public final C2259671DPu LJIJJLI(int i, int i2, int i3, int i4) {
        return new C2259671DPu(i, i2, i3, i4, 0, null);
    }

    @Override // com.ss.android.ugc.aweme.emoji.service.IEmojiService
    public final IEmojiChoosePanel getEmojiChoosePanel(int i, IBaseEmojiView inputApi, ViewGroup parentContainer, EmojiChooseParams emojiChooseParams) {
        Intrinsics.checkNotNullParameter(inputApi, "inputApi");
        Intrinsics.checkNotNullParameter(parentContainer, "parentContainer");
        Intrinsics.checkNotNullParameter(emojiChooseParams, "emojiChooseParams");
        long jCurrentTimeMillis = System.currentTimeMillis();
        C1740780vI9 c1740780vI9 = new C1740780vI9(i, inputApi, parentContainer, emojiChooseParams);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("createPanel cost=");
        sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
        IMLog.i(StringBuilderCache.release(sb));
        return c1740780vI9;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.05Dk] */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.05Dk] */
    @Override // com.ss.android.ugc.aweme.emoji.service.IEmojiService
    public final C1358905Dk LJJIJIIJI(int i, RecyclerView recyclerView, final IBaseEmojiView iBaseEmojiView, final View view, final int i2, final boolean z, final boolean z2) {
        if (i == 2) {
            return new AbstractC1359205Dn<Object>(iBaseEmojiView, view, i2, z, z2) { // from class: X.05Dk
                public final IBaseEmojiView a;
                public final View b;
                public final int c;
                public final boolean d;
                public final boolean e;
                public final ArrayList<Object> f = new ArrayList<>();

                @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                public final int getItemCount() {
                    int i3;
                    int size = this.f.size();
                    if (this.b == null) {
                        i3 = 0;
                    } else {
                        i3 = 1;
                    }
                    return size + i3;
                }

                @Override // X.AbstractC1359205Dn
                public final void setData(List<? extends Object> list) {
                    this.f.clear();
                    if (list != null && !list.isEmpty()) {
                        this.f.addAll(list);
                    }
                    notifyDataSetChanged();
                }

                @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                public final int getItemViewType(int i3) {
                    if (this.f.size() > i3 && i3 >= 0) {
                        if (this.e) {
                            return 11;
                        }
                        if (this.b == null || i3 != this.f.size()) {
                            return 10;
                        }
                        return Constants.ASSEMBLE_PUSH_RETRY_INTERVAL;
                    }
                    return 0;
                }

                @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i3) {
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    if (i3 != 10) {
                        if (i3 != 11) {
                            ViewOnClickListenerC1243604n1 viewOnClickListenerC1243604n1 = new ViewOnClickListenerC1243604n1(this.b);
                            viewOnClickListenerC1243604n1.setIsRecyclable(false);
                            return viewOnClickListenerC1243604n1;
                        }
                        return new ViewOnClickListenerC1358805Dj(parent, this.a, this.c, this.d);
                    }
                    return new ViewOnClickListenerC1359005Dl(parent, this.a, this.c, this.d);
                }

                @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i3) {
                    BaseEmoji baseEmoji;
                    BaseEmoji baseEmoji2;
                    Intrinsics.checkNotNullParameter(holder, "holder");
                    if (holder instanceof ViewOnClickListenerC1359005Dl) {
                        ViewOnClickListenerC1359005Dl viewOnClickListenerC1359005Dl = (ViewOnClickListenerC1359005Dl) holder;
                        Object obj = this.f.get(i3);
                        if ((obj instanceof BaseEmoji) && (baseEmoji2 = (BaseEmoji) obj) != null) {
                            viewOnClickListenerC1359005Dl.c = baseEmoji2;
                            EmojiViewHelper.LIZ(viewOnClickListenerC1359005Dl.a, baseEmoji2);
                            if (!TextUtils.isEmpty(baseEmoji2.getText())) {
                                viewOnClickListenerC1359005Dl.a.setContentDescription(baseEmoji2.getText());
                                return;
                            }
                            return;
                        }
                        viewOnClickListenerC1359005Dl.getClass();
                        return;
                    }
                    if (holder instanceof ViewOnClickListenerC1358805Dj) {
                        ViewOnClickListenerC1358805Dj viewOnClickListenerC1358805Dj = (ViewOnClickListenerC1358805Dj) holder;
                        Object obj2 = this.f.get(i3);
                        if ((obj2 instanceof BaseEmoji) && (baseEmoji = (BaseEmoji) obj2) != null) {
                            viewOnClickListenerC1358805Dj.d = baseEmoji;
                            if (TextUtils.isEmpty(baseEmoji.getText())) {
                                return;
                            }
                            viewOnClickListenerC1358805Dj.b.setText(baseEmoji.getText());
                            return;
                        }
                        viewOnClickListenerC1358805Dj.getClass();
                        return;
                    }
                    if (!(holder instanceof ViewOnClickListenerC1243604n1)) {
                        return;
                    }
                    holder.getClass();
                }

                {
                    this.a = iBaseEmojiView;
                    this.b = view;
                    this.c = i2;
                    this.d = z;
                    this.e = z2;
                }
            };
        }
        return new AbstractC1359205Dn<Object>(iBaseEmojiView, view, i2, z, z2) { // from class: X.05Dk
            public final IBaseEmojiView a;
            public final View b;
            public final int c;
            public final boolean d;
            public final boolean e;
            public final ArrayList<Object> f = new ArrayList<>();

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final int getItemCount() {
                int i3;
                int size = this.f.size();
                if (this.b == null) {
                    i3 = 0;
                } else {
                    i3 = 1;
                }
                return size + i3;
            }

            @Override // X.AbstractC1359205Dn
            public final void setData(List<? extends Object> list) {
                this.f.clear();
                if (list != null && !list.isEmpty()) {
                    this.f.addAll(list);
                }
                notifyDataSetChanged();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final int getItemViewType(int i3) {
                if (this.f.size() > i3 && i3 >= 0) {
                    if (this.e) {
                        return 11;
                    }
                    if (this.b == null || i3 != this.f.size()) {
                        return 10;
                    }
                    return Constants.ASSEMBLE_PUSH_RETRY_INTERVAL;
                }
                return 0;
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i3) {
                Intrinsics.checkNotNullParameter(parent, "parent");
                if (i3 != 10) {
                    if (i3 != 11) {
                        ViewOnClickListenerC1243604n1 viewOnClickListenerC1243604n1 = new ViewOnClickListenerC1243604n1(this.b);
                        viewOnClickListenerC1243604n1.setIsRecyclable(false);
                        return viewOnClickListenerC1243604n1;
                    }
                    return new ViewOnClickListenerC1358805Dj(parent, this.a, this.c, this.d);
                }
                return new ViewOnClickListenerC1359005Dl(parent, this.a, this.c, this.d);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i3) {
                BaseEmoji baseEmoji;
                BaseEmoji baseEmoji2;
                Intrinsics.checkNotNullParameter(holder, "holder");
                if (holder instanceof ViewOnClickListenerC1359005Dl) {
                    ViewOnClickListenerC1359005Dl viewOnClickListenerC1359005Dl = (ViewOnClickListenerC1359005Dl) holder;
                    Object obj = this.f.get(i3);
                    if ((obj instanceof BaseEmoji) && (baseEmoji2 = (BaseEmoji) obj) != null) {
                        viewOnClickListenerC1359005Dl.c = baseEmoji2;
                        EmojiViewHelper.LIZ(viewOnClickListenerC1359005Dl.a, baseEmoji2);
                        if (!TextUtils.isEmpty(baseEmoji2.getText())) {
                            viewOnClickListenerC1359005Dl.a.setContentDescription(baseEmoji2.getText());
                            return;
                        }
                        return;
                    }
                    viewOnClickListenerC1359005Dl.getClass();
                    return;
                }
                if (holder instanceof ViewOnClickListenerC1358805Dj) {
                    ViewOnClickListenerC1358805Dj viewOnClickListenerC1358805Dj = (ViewOnClickListenerC1358805Dj) holder;
                    Object obj2 = this.f.get(i3);
                    if ((obj2 instanceof BaseEmoji) && (baseEmoji = (BaseEmoji) obj2) != null) {
                        viewOnClickListenerC1358805Dj.d = baseEmoji;
                        if (TextUtils.isEmpty(baseEmoji.getText())) {
                            return;
                        }
                        viewOnClickListenerC1358805Dj.b.setText(baseEmoji.getText());
                        return;
                    }
                    viewOnClickListenerC1358805Dj.getClass();
                    return;
                }
                if (!(holder instanceof ViewOnClickListenerC1243604n1)) {
                    return;
                }
                holder.getClass();
            }

            {
                this.a = iBaseEmojiView;
                this.b = view;
                this.c = i2;
                this.d = z;
                this.e = z2;
            }
        };
    }
}
