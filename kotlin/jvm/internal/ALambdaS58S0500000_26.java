package kotlin.jvm.internal;

import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.search.entrance.visual.pause_tag.VideoSearchTagPresenter;
import com.ss.android.ugc.aweme.search.entrance.visual.pause_tag.ui.SearchTagView;
import com.ss.android.ugc.aweme.search.visualsearch.searchvtag.SearchVTagInfo;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public class ALambdaS58S0500000_26 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS58S0500000_26 aLambdaS58S0500000_26) throws JSONException {
        VideoSearchTagPresenter videoSearchTagPresenter = (VideoSearchTagPresenter) aLambdaS58S0500000_26.l4;
        List<SearchTagView> list = (List) aLambdaS58S0500000_26.l3;
        videoSearchTagPresenter.i = list;
        videoSearchTagPresenter.c0((List) aLambdaS58S0500000_26.l1, list, (JSONObject) aLambdaS58S0500000_26.l2);
        ((VideoSearchTagPresenter) aLambdaS58S0500000_26.l4).a0(false);
        ((Function1) aLambdaS58S0500000_26.l0).invoke(Boolean.FALSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS58S0500000_26 aLambdaS58S0500000_26) throws JSONException {
        CrashlyticsWrapper.log(4, "VideoSearchTagPresenter-Pitaya", "timeout");
        VideoSearchTagPresenter videoSearchTagPresenter = (VideoSearchTagPresenter) aLambdaS58S0500000_26.l4;
        List<SearchTagView> list = (List) aLambdaS58S0500000_26.l3;
        videoSearchTagPresenter.i = list;
        videoSearchTagPresenter.c0((List) aLambdaS58S0500000_26.l1, list, (JSONObject) aLambdaS58S0500000_26.l2);
        ((Function1) aLambdaS58S0500000_26.l0).invoke(Boolean.TRUE);
        ((VideoSearchTagPresenter) aLambdaS58S0500000_26.l4).a0(false);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS58S0500000_26(VideoSearchTagPresenter videoSearchTagPresenter, VideoSearchTagPresenter videoSearchTagPresenter2, List<SearchTagView> list, List<SearchVTagInfo> list2, JSONObject jSONObject, Function1<? super Boolean, Unit> function1) {
        super(0);
        this.$t = function1;
        this.l4 = videoSearchTagPresenter;
        this.l3 = videoSearchTagPresenter2;
        this.l1 = list;
        this.l2 = list2;
        this.l0 = jSONObject;
    }
}
