package com.ss.android.ugc.aweme.feed.quick.presenter;

import X.C21578319Qc;
import X.C21578819Qh;
import X.InterfaceC20352514dc;
import X.InterfaceC21579719Qq;
import android.net.Uri;
import android.util.LruCache;
import com.bytedance.android.ec.hybrid.list.util.ECDensityUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.BottomBarInfo;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.search.helper.SearchWordTypeManager;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.ugc.aweme.Icon;
import com.ss.ugc.aweme.SuggestOneWordOfSearchCommonBar;
import com.ss.ugc.aweme.SuggestWord;
import com.ss.ugc.aweme.SuggestWordOfSearchCommonBar;
import com.ss.ugc.aweme.SuggestWordOfSearchCommonBarExtraInfo;
import com.ss.ugc.aweme.UiInfoOfCommonSearchBar;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class CommonPrioritySearchBarModel extends SearchBarModel {
    public static final Lazy<LruCache<String, CommonPrioritySearchBarModel>> LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(546));
    public final InterfaceC20352514dc LIZLLL;
    public Uri LJ;

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.SearchBarModel
    public final String LJII(String str) {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.SearchBarModel
    public final String LJIILJJIL() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.SearchBarModel
    public final SuggestWord LJIILL() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.SearchBarModel
    public final String LJIL() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.SearchBarModel
    public final String LJIIIIZZ() {
        Uri uriLJJIJIIJI = LJJIJIIJI();
        if (uriLJJIJIIJI != null) {
            return uriLJJIJIIJI.getQueryParameter("suggest_words_extra");
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.SearchBarModel
    public final SuggestWordOfSearchCommonBar LJIILLIIL() {
        InterfaceC20352514dc interfaceC20352514dc = this.LIZLLL;
        if (interfaceC20352514dc instanceof SuggestWordOfSearchCommonBar) {
            return (SuggestWordOfSearchCommonBar) interfaceC20352514dc;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.SearchBarModel
    public final UiInfoOfCommonSearchBar LJJ() {
        SuggestWordOfSearchCommonBar suggestWordOfSearchCommonBarLJIILLIIL = LJIILLIIL();
        if (suggestWordOfSearchCommonBarLJIILLIIL != null) {
            return suggestWordOfSearchCommonBarLJIILLIIL.getUiInfo();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.SearchBarModel
    public final C21578819Qh LJJI() {
        InterfaceC21579719Qq interfaceC21579719QqLJIJJLI;
        SuggestOneWordOfSearchCommonBar suggestOneWordOfSearchCommonBar;
        InterfaceC20352514dc interfaceC20352514dc = this.LIZLLL;
        String info = null;
        if (interfaceC20352514dc != null) {
            interfaceC21579719QqLJIJJLI = LJIJJLI(interfaceC20352514dc);
        } else {
            interfaceC21579719QqLJIJJLI = null;
        }
        if ((interfaceC21579719QqLJIJJLI instanceof SuggestOneWordOfSearchCommonBar) && (suggestOneWordOfSearchCommonBar = (SuggestOneWordOfSearchCommonBar) interfaceC21579719QqLJIJJLI) != null) {
            info = suggestOneWordOfSearchCommonBar.getInfo();
        }
        return (C21578819Qh) GsonUtil.fromJson(info, C21578819Qh.class);
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.SearchBarModel
    public final boolean LJJIIZ() {
        SuggestWordOfSearchCommonBar suggestWordOfSearchCommonBar;
        SuggestWordOfSearchCommonBarExtraInfo extraInfo;
        InterfaceC20352514dc interfaceC20352514dc = this.LIZLLL;
        if (interfaceC20352514dc instanceof SuggestWordOfSearchCommonBar) {
            suggestWordOfSearchCommonBar = (SuggestWordOfSearchCommonBar) interfaceC20352514dc;
        } else {
            suggestWordOfSearchCommonBar = null;
        }
        boolean z = false;
        if (suggestWordOfSearchCommonBar != null && (extraInfo = suggestWordOfSearchCommonBar.getExtraInfo()) != null && extraInfo.getMultiIntention() == 0) {
            z = true;
        }
        return !z;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.SearchBarModel
    public final String LIZJ() {
        UiInfoOfCommonSearchBar uiInfo;
        List<Icon> icon;
        SuggestWordOfSearchCommonBar suggestWordOfSearchCommonBarLJIILLIIL = LJIILLIIL();
        if (suggestWordOfSearchCommonBarLJIILLIIL != null && (uiInfo = suggestWordOfSearchCommonBarLJIILLIIL.getUiInfo()) != null && (icon = uiInfo.getIcon()) != null) {
            for (Icon icon2 : icon) {
                if (icon2.isArrowIcon()) {
                    return icon2.getUri();
                }
            }
            return null;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.SearchBarModel
    public final int LIZLLL() {
        UiInfoOfCommonSearchBar uiInfo;
        List<Icon> icon;
        SuggestWordOfSearchCommonBar suggestWordOfSearchCommonBarLJIILLIIL = LJIILLIIL();
        if (suggestWordOfSearchCommonBarLJIILLIIL != null && (uiInfo = suggestWordOfSearchCommonBarLJIILLIIL.getUiInfo()) != null && (icon = uiInfo.getIcon()) != null) {
            for (Icon icon2 : icon) {
                if (icon2.isArrowIcon()) {
                    return icon2.getNotShow();
                }
            }
            return 0;
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.SearchBarModel
    public final String LJ() {
        List<Icon> icon;
        UiInfoOfCommonSearchBar uiInfoOfCommonSearchBarLJJ = LJJ();
        if (uiInfoOfCommonSearchBarLJJ != null && (icon = uiInfoOfCommonSearchBarLJJ.getIcon()) != null) {
            for (Icon icon2 : icon) {
                if (icon2.isShoppingCarIcon()) {
                    return icon2.getUri();
                }
            }
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.SearchBarModel
    public final int LJFF() {
        List<Icon> icon;
        UiInfoOfCommonSearchBar uiInfoOfCommonSearchBarLJJ = LJJ();
        if (uiInfoOfCommonSearchBarLJJ != null && (icon = uiInfoOfCommonSearchBarLJJ.getIcon()) != null) {
            for (Icon icon2 : icon) {
                if (icon2.isShoppingCarIcon()) {
                    String height = icon2.getHeight();
                    if (height != null) {
                        return ECDensityUtil.INSTANCE.getDp(Integer.valueOf(Integer.parseInt(height)));
                    }
                    return -1;
                }
            }
            return -1;
        }
        return -1;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.SearchBarModel
    public final int LJI() {
        List<Icon> icon;
        UiInfoOfCommonSearchBar uiInfoOfCommonSearchBarLJJ = LJJ();
        if (uiInfoOfCommonSearchBarLJJ != null && (icon = uiInfoOfCommonSearchBarLJJ.getIcon()) != null) {
            for (Icon icon2 : icon) {
                if (icon2.isShoppingCarIcon()) {
                    String width = icon2.getWidth();
                    if (width != null) {
                        return ECDensityUtil.INSTANCE.getDp(Integer.valueOf(Integer.parseInt(width)));
                    }
                    return -1;
                }
            }
            return -1;
        }
        return -1;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.SearchBarModel
    public final String LJIIIZ() {
        List<Icon> icon;
        UiInfoOfCommonSearchBar uiInfoOfCommonSearchBarLJJ = LJJ();
        if (uiInfoOfCommonSearchBarLJJ != null && (icon = uiInfoOfCommonSearchBarLJJ.getIcon()) != null) {
            for (Icon icon2 : icon) {
                if (icon2.isStartIcon()) {
                    return icon2.getUri();
                }
            }
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.SearchBarModel
    public final int LJIIJJI() {
        List<Icon> icon;
        UiInfoOfCommonSearchBar uiInfoOfCommonSearchBarLJJ = LJJ();
        if (uiInfoOfCommonSearchBarLJJ != null && (icon = uiInfoOfCommonSearchBarLJJ.getIcon()) != null) {
            for (Icon icon2 : icon) {
                if (icon2.isMarketingIcon()) {
                    String height = icon2.getHeight();
                    if (height != null) {
                        return ECDensityUtil.INSTANCE.getDp(Integer.valueOf(Integer.parseInt(height)));
                    }
                    return -1;
                }
            }
            return -1;
        }
        return -1;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.SearchBarModel
    public final String LJIIL() {
        List<Icon> icon;
        UiInfoOfCommonSearchBar uiInfoOfCommonSearchBarLJJ = LJJ();
        if (uiInfoOfCommonSearchBarLJJ != null && (icon = uiInfoOfCommonSearchBarLJJ.getIcon()) != null) {
            for (Icon icon2 : icon) {
                if (icon2.isMarketingIcon()) {
                    return icon2.getUri();
                }
            }
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.SearchBarModel
    public final int LJIILIIL() {
        List<Icon> icon;
        UiInfoOfCommonSearchBar uiInfoOfCommonSearchBarLJJ = LJJ();
        if (uiInfoOfCommonSearchBarLJJ != null && (icon = uiInfoOfCommonSearchBarLJJ.getIcon()) != null) {
            for (Icon icon2 : icon) {
                if (icon2.isMarketingIcon()) {
                    String width = icon2.getWidth();
                    if (width != null) {
                        return ECDensityUtil.INSTANCE.getDp(Integer.valueOf(Integer.parseInt(width)));
                    }
                    return -1;
                }
            }
            return -1;
        }
        return -1;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.SearchBarModel
    public final boolean LJJIFFI() {
        List<Icon> icon;
        UiInfoOfCommonSearchBar uiInfoOfCommonSearchBarLJJ = LJJ();
        if (uiInfoOfCommonSearchBarLJJ != null && (icon = uiInfoOfCommonSearchBarLJJ.getIcon()) != null) {
            Iterator<T> it = icon.iterator();
            while (it.hasNext()) {
                if (((Icon) it.next()).isShoppingCarIcon()) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.SearchBarModel
    public final boolean LJJII() {
        List<Icon> icon;
        UiInfoOfCommonSearchBar uiInfoOfCommonSearchBarLJJ = LJJ();
        if (uiInfoOfCommonSearchBarLJJ != null && (icon = uiInfoOfCommonSearchBarLJJ.getIcon()) != null) {
            Iterator<T> it = icon.iterator();
            while (it.hasNext()) {
                if (((Icon) it.next()).isStartIcon()) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public final Uri LJJIJIIJI() {
        String schema;
        List<SuggestOneWordOfSearchCommonBar> words;
        SuggestOneWordOfSearchCommonBar suggestOneWordOfSearchCommonBar;
        int i = this.LIZIZ;
        if (i != 0) {
            return LJIJ(i);
        }
        if (this.LJ == null) {
            SuggestWordOfSearchCommonBar suggestWordOfSearchCommonBarLJIILLIIL = LJIILLIIL();
            if (suggestWordOfSearchCommonBarLJIILLIIL != null && (words = suggestWordOfSearchCommonBarLJIILLIIL.getWords()) != null && (suggestOneWordOfSearchCommonBar = (SuggestOneWordOfSearchCommonBar) CollectionsKt___CollectionsKt.firstOrNull((List) words)) != null) {
                schema = suggestOneWordOfSearchCommonBar.getSchema();
            } else {
                schema = null;
            }
            this.LJ = Uri.parse(schema);
        }
        return this.LJ;
    }

    public CommonPrioritySearchBarModel(InterfaceC20352514dc interfaceC20352514dc) {
        this.LIZLLL = interfaceC20352514dc;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.SearchBarModel
    public final List<InterfaceC21579719Qq> LJIJJ(InterfaceC20352514dc suggestWord) {
        Intrinsics.checkNotNullParameter(suggestWord, "suggestWord");
        SuggestWordOfSearchCommonBar suggestWordOfSearchCommonBarLJIILLIIL = LJIILLIIL();
        if (suggestWordOfSearchCommonBarLJIILLIIL != null) {
            return suggestWordOfSearchCommonBarLJIILLIIL.getWords();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.SearchBarModel
    public final InterfaceC21579719Qq LJIJJLI(InterfaceC20352514dc suggestWord) {
        List<SuggestOneWordOfSearchCommonBar> words;
        Intrinsics.checkNotNullParameter(suggestWord, "suggestWord");
        SuggestWordOfSearchCommonBar suggestWordOfSearchCommonBarLJIILLIIL = LJIILLIIL();
        if (suggestWordOfSearchCommonBarLJIILLIIL != null && (words = suggestWordOfSearchCommonBarLJIILLIIL.getWords()) != null) {
            return (SuggestOneWordOfSearchCommonBar) CollectionsKt___CollectionsKt.getOrNull(words, this.LIZIZ);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.SearchBarModel
    public final boolean LJJIIZI(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (C21578319Qc.LIZIZ(aweme) == null) {
            return false;
        }
        return C21578319Qc.LIZLLL(aweme).LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.SearchBarModel
    public final HashMap<String, String> LIZIZ(VideoItemParams videoItemParams) {
        HashMap<String, String> map;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        BottomBarInfo bottomBarInfoLIZIZ = C21578319Qc.LIZIZ(videoItemParams.getAweme());
        if (bottomBarInfoLIZIZ != null && (map = bottomBarInfoLIZIZ.tracerInfo) != null && (!map.isEmpty())) {
            return bottomBarInfoLIZIZ.tracerInfo;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.SearchBarModel
    public final Uri LJIJ(int i) {
        List<SuggestOneWordOfSearchCommonBar> words;
        SuggestOneWordOfSearchCommonBar suggestOneWordOfSearchCommonBar;
        String schema;
        SuggestWordOfSearchCommonBar suggestWordOfSearchCommonBarLJIILLIIL = LJIILLIIL();
        if (suggestWordOfSearchCommonBarLJIILLIIL == null || (words = suggestWordOfSearchCommonBarLJIILLIIL.getWords()) == null || (suggestOneWordOfSearchCommonBar = (SuggestOneWordOfSearchCommonBar) CollectionsKt___CollectionsKt.getOrNull(words, i)) == null || (schema = suggestOneWordOfSearchCommonBar.getSchema()) == null || schema.length() <= 0) {
            return null;
        }
        return Uri.parse(schema);
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.SearchBarModel
    public final HashMap<String, String> LJJIJ(VideoItemParams videoItemParams) {
        HashMap<String, String> map;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        BottomBarInfo bottomBarInfoLIZIZ = C21578319Qc.LIZIZ(videoItemParams.getAweme());
        if (bottomBarInfoLIZIZ != null && (map = bottomBarInfoLIZIZ.tracerInfo) != null && (!map.isEmpty())) {
            return bottomBarInfoLIZIZ.tracerInfo;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.SearchBarModel
    public final String LJIIZILJ(int i) {
        String schema;
        String queryParameter;
        List<SuggestOneWordOfSearchCommonBar> words;
        SuggestOneWordOfSearchCommonBar suggestOneWordOfSearchCommonBar;
        try {
            SuggestWordOfSearchCommonBar suggestWordOfSearchCommonBarLJIILLIIL = LJIILLIIL();
            if (suggestWordOfSearchCommonBarLJIILLIIL != null && (words = suggestWordOfSearchCommonBarLJIILLIIL.getWords()) != null && (suggestOneWordOfSearchCommonBar = (SuggestOneWordOfSearchCommonBar) CollectionsKt___CollectionsKt.getOrNull(words, i)) != null) {
                schema = suggestOneWordOfSearchCommonBar.getSchema();
            } else {
                schema = null;
            }
            Uri uri = Uri.parse(schema);
            if (uri == null || (queryParameter = uri.getQueryParameter("client_server_extra")) == null) {
                queryParameter = "";
            }
            return new JSONObject(queryParameter).optString("sub_words_source");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.q.pre.com162", "getSchemaOfSubWordsSource$common_feed_release", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.SearchBarModel
    public final void LIZ(SmartRoute router, InterfaceC21579719Qq word, boolean z) {
        Uri uriLJJIJIIJI;
        String queryParameter;
        Intrinsics.checkNotNullParameter(router, "router");
        Intrinsics.checkNotNullParameter(word, "word");
        if (z && (uriLJJIJIIJI = LJJIJIIJI()) != null && (queryParameter = uriLJJIJIIJI.getQueryParameter(MiPushMessage.KEY_EXTRA)) != null) {
            try {
                String type = new JSONObject(queryParameter).optString("recommend_word_type");
                if (type != null && (!StringsKt__StringsKt.isBlank(type))) {
                    Lazy lazy = SearchWordTypeManager.LIZ;
                    String wordOfOneWord = word.getWordOfOneWord();
                    Intrinsics.checkNotNullParameter(type, "type");
                    if (wordOfOneWord != null) {
                        SearchWordTypeManager.LIZJ().storeString(wordOfOneWord, type);
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.q.pre.com162", "adjustExtraTransitToServer$common_feed_release", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }
}
