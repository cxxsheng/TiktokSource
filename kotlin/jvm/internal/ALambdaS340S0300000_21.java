package kotlin.jvm.internal;

import X.C0YD0;
import X.C0YDE;
import X.C0YDK;
import X.C0YR2;
import X.C8398039t;
import X.C860320XiF;
import X.C861140XjZ;
import X.C861570XkG;
import X.C862500Xll;
import X.C862750XmA;
import X.C874000YAh;
import X.InterfaceC1992507kW;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.base.module.photoalbum.SearchNewGridPhotosPresenter;
import com.ss.android.ugc.aweme.discover.absettings.SearchAlbumJumpStyleAB;
import com.ss.android.ugc.aweme.discover.mixfeed.helper.SearchPhotoAlbumOptHelper;
import com.ss.android.ugc.aweme.discover.mixfeed.mob.SearchCardMobHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.search.ShortAnswer;
import com.ss.android.ugc.aweme.feed.model.search.VideoAbstract;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenterKt;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchBackGestureOptimize;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchBackGestureOptimizeConfig;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.mob.SearchResultClickMobEvent;
import com.ss.android.ugc.aweme.views.MaxLinesEllipsizeEndTextView;
import com.ss.ugc.aweme.DcmInfo;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.HashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function2;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public class ALambdaS340S0300000_21 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS340S0300000_21 aLambdaS340S0300000_21, Object obj, Object obj2) {
        String str;
        ItemMobParam itemMobParam;
        Bundle bundle = (Bundle) obj;
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter((C0YDE) obj2, "<unused var>");
        Aweme aweme = (Aweme) aLambdaS340S0300000_21.l0;
        if (aweme != null) {
            C0YD0 c0yd0 = (C0YD0) aLambdaS340S0300000_21.l1;
            View view = (View) aLambdaS340S0300000_21.l2;
            Context contextLIZ = null;
            if (c0yd0 != null && (itemMobParam = c0yd0.LIZLLL) != null) {
                str = itemMobParam.LJII;
            } else {
                str = null;
            }
            SearchBackGestureOptimizeConfig searchBackGestureOptimizeConfig = SearchBackGestureOptimize.LIZ;
            if (view != null) {
                contextLIZ = C0YDK.LIZ(view);
            }
            if (SearchBackGestureOptimize.LJ(contextLIZ) && Intrinsics.areEqual(str, "general_search")) {
                C0YDK.LIZLLL(bundle, aweme, c0yd0);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS340S0300000_21 aLambdaS340S0300000_21, Object obj, Object obj2) throws JSONException {
        QLiveData<C861570XkG> qLiveData;
        int i;
        int i2;
        ItemMobParam itemMobParam;
        ShortAnswer shortAnswer;
        Integer numValueOf;
        int size;
        DcmInfo dcmInfo;
        String aid;
        String authorUid;
        String str;
        String str2;
        String aid2;
        String str3;
        int i3;
        String contentText;
        ItemMobParam itemMobParamLIZJ;
        ItemMobParam itemMobParamLIZJ2;
        List<ImageUrlStruct> list;
        VideoAbstract videoAbstract;
        int iIntValue = ((Number) obj).intValue();
        View clickView = (View) obj2;
        Intrinsics.checkNotNullParameter(clickView, "clickView");
        String str4 = null;
        if (SearchAlbumJumpStyleAB.LIZ()) {
            SearchNewGridPhotosPresenter searchNewGridPhotosPresenter = (SearchNewGridPhotosPresenter) aLambdaS340S0300000_21.l2;
            SearchPhotoAlbumOptHelper.LIZJ(searchNewGridPhotosPresenter.j, searchNewGridPhotosPresenter.getView(), clickView, (Aweme) aLambdaS340S0300000_21.l0, QPresenterKt.getContext((SearchNewGridPhotosPresenter) aLambdaS340S0300000_21.l2), ((SearchCardParams) aLambdaS340S0300000_21.l1).LIZJ(), Integer.valueOf(iIntValue), null, null, null, null, 1984);
        } else {
            SearchNewGridPhotosPresenter searchNewGridPhotosPresenter2 = (SearchNewGridPhotosPresenter) aLambdaS340S0300000_21.l2;
            C861140XjZ c861140XjZ = (C861140XjZ) searchNewGridPhotosPresenter2.getQContext().vmOfManager(C861140XjZ.class);
            if (c861140XjZ != null && (qLiveData = c861140XjZ.n) != null) {
                C861570XkG c861570XkG = new C861570XkG(null, 65535);
                c861570XkG.LJIIJJI = Integer.valueOf(searchNewGridPhotosPresenter2.j.LIZ);
                qLiveData.postValue(c861570XkG);
            }
        }
        SearchNewGridPhotosPresenter searchNewGridPhotosPresenter3 = (SearchNewGridPhotosPresenter) aLambdaS340S0300000_21.l2;
        int iLIZ = C860320XiF.LIZ(searchNewGridPhotosPresenter3.getAweme());
        int i4 = 1;
        if ((iLIZ & 1) != 0) {
            i = 1;
        } else {
            i = 0;
        }
        if ((iLIZ & 16) != 0) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        if ((iLIZ & 256) != 0) {
            i2 = 2;
        }
        SearchCardParams searchCardParams = searchNewGridPhotosPresenter3.h;
        if (searchCardParams == null || (itemMobParam = searchCardParams.LIZJ()) == null) {
            ItemMobParam.LJLIL.getClass();
            itemMobParam = new ItemMobParam();
        }
        boolean misLongDesc = ((MaxLinesEllipsizeEndTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(searchNewGridPhotosPresenter3.getQContext().getUiManager().rootView(), R.id.tv_desc)).getMisLongDesc();
        Aweme aweme = searchNewGridPhotosPresenter3.getAweme();
        if (aweme != null && (videoAbstract = aweme.videoAbstract) != null) {
            shortAnswer = videoAbstract.getShortAnswer();
        } else {
            shortAnswer = null;
        }
        SearchResultClickMobEvent searchResultClickMobEventLIZIZ = C862750XmA.LIZIZ(itemMobParam);
        SearchCardParams searchCardParams2 = searchNewGridPhotosPresenter3.h;
        if (searchCardParams2 != null) {
            numValueOf = Integer.valueOf(searchCardParams2.p);
        } else {
            numValueOf = null;
        }
        searchResultClickMobEventLIZIZ.LJJLIIJ(numValueOf);
        searchResultClickMobEventLIZIZ.LJLLI("0");
        searchResultClickMobEventLIZIZ.LJZ(SearchCardMobHelper.LIZLLL(searchNewGridPhotosPresenter3.getAweme()));
        searchResultClickMobEventLIZIZ.LJJI("button_type", "click_photo");
        Aweme aweme2 = searchNewGridPhotosPresenter3.getAweme();
        if (aweme2 != null && (list = aweme2.images) != null) {
            size = list.size();
        } else {
            size = 0;
        }
        searchResultClickMobEventLIZIZ.LJJIZ(Integer.valueOf(size));
        searchResultClickMobEventLIZIZ.appendExtraParams(C0YR2.LJ(searchNewGridPhotosPresenter3.getAweme(), "search_result_click", itemMobParam.LJII, itemMobParam));
        SearchResultClickMobEvent searchResultClickMobEvent = searchResultClickMobEventLIZIZ;
        Aweme aweme3 = searchNewGridPhotosPresenter3.getAweme();
        if (aweme3 != null) {
            dcmInfo = aweme3.getDcmInfo();
        } else {
            dcmInfo = null;
        }
        searchResultClickMobEvent.LJJIJ(dcmInfo, false);
        Aweme aweme4 = searchNewGridPhotosPresenter3.getAweme();
        if (aweme4 != null) {
            aid = aweme4.getAid();
        } else {
            aid = null;
        }
        searchResultClickMobEvent.LJJIJIL(aid);
        searchResultClickMobEvent.LJJII(searchNewGridPhotosPresenter3.getView(), "a1128.b9768.c009510.d0");
        Aweme aweme5 = searchNewGridPhotosPresenter3.getAweme();
        if (aweme5 != null) {
            authorUid = aweme5.getAuthorUid();
        } else {
            authorUid = null;
        }
        C8398039t c8398039t = InterfaceC1992507kW.LIZ;
        searchResultClickMobEvent.LJ("author_id", authorUid, c8398039t);
        if (misLongDesc) {
            str = "long_text";
        } else {
            str = "short_text";
        }
        searchResultClickMobEvent.LJ("with_feature", str, c8398039t);
        searchResultClickMobEvent.LJ("mix_pic_type", C874000YAh.LIZJ(searchNewGridPhotosPresenter3.getAweme()), c8398039t);
        searchResultClickMobEvent.LJ("is_red", String.valueOf(i2), c8398039t);
        searchResultClickMobEvent.LJ("is_bold", String.valueOf(i), c8398039t);
        searchResultClickMobEvent.LJ("video_tag", C874000YAh.LJ(searchNewGridPhotosPresenter3.getAweme()), c8398039t);
        Pair[] pairArr = new Pair[1];
        JSONObject jSONObject = new JSONObject();
        SearchCardParams searchCardParams3 = searchNewGridPhotosPresenter3.h;
        if (searchCardParams3 != null && (itemMobParamLIZJ2 = searchCardParams3.LIZJ()) != null) {
            str2 = itemMobParamLIZJ2.LJIIL;
        } else {
            str2 = null;
        }
        jSONObject.put("search_id", str2);
        Aweme aweme6 = searchNewGridPhotosPresenter3.getAweme();
        if (aweme6 != null) {
            aid2 = aweme6.getAid();
        } else {
            aid2 = null;
        }
        jSONObject.put("search_result_id", aid2);
        SearchCardParams searchCardParams4 = searchNewGridPhotosPresenter3.h;
        if (searchCardParams4 != null && (itemMobParamLIZJ = searchCardParams4.LIZJ()) != null) {
            str3 = itemMobParamLIZJ.LJFF;
        } else {
            str3 = null;
        }
        jSONObject.put("search_keyword", str3);
        jSONObject.put("enter_from", "general_search");
        jSONObject.put("token_type", SearchCardMobHelper.LIZLLL(searchNewGridPhotosPresenter3.getAweme()));
        pairArr[0] = TuplesKt.to("search_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(pairArr);
        if (mapHashMapOf != null) {
            str4 = (String) mapHashMapOf.get("search_params");
        }
        searchResultClickMobEvent.LJ("search_params", str4, c8398039t);
        if (shortAnswer != null && (contentText = shortAnswer.getContentText()) != null && contentText.length() != 0) {
            i3 = 0;
        } else {
            i3 = 1;
        }
        searchResultClickMobEvent.LJ("has_topic_sentence", String.valueOf(i3 ^ 1), c8398039t);
        if (shortAnswer == null) {
            i4 = 0;
        }
        searchResultClickMobEvent.LJ("is_search_selected", String.valueOf(i4), c8398039t);
        searchResultClickMobEvent.post();
        C862500Xll c862500Xll = ((SearchNewGridPhotosPresenter) aLambdaS340S0300000_21.l2).k;
        if (c862500Xll != null) {
            c862500Xll.LIZIZ();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS340S0300000_21(SearchNewGridPhotosPresenter searchNewGridPhotosPresenter, Aweme aweme, SearchCardParams searchCardParams, int i) {
        super(2);
        this.$t = i;
        this.l2 = searchNewGridPhotosPresenter;
        this.l0 = aweme;
        this.l1 = searchCardParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS340S0300000_21(Aweme aweme, C0YD0 c0yd0, View view, int i) {
        super(2);
        this.$t = i;
        this.l0 = aweme;
        this.l1 = c0yd0;
        this.l2 = view;
    }
}
