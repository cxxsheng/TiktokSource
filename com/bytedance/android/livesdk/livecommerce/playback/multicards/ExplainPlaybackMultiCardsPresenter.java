package com.bytedance.android.livesdk.livecommerce.playback.multicards;

import X.C0OF1;
import X.C2308241FGp;
import X.C620230OEg;
import X.C620250OEi;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.ec.live.api.commerce.IECExternalWidget;
import com.bytedance.android.ec.model.playback.AuthorInfo;
import com.bytedance.android.livesdk.livecommerce.playback.main.ExplainPlaybackViewModel;
import com.bytedance.android.livesdk.livecommerce.playback.model.ExplainPlaybackFinalParams;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class ExplainPlaybackMultiCardsPresenter extends QFragmentPresenter {
    public FrameLayout a;
    public IECExternalWidget b;
    public final Lazy c;

    public final ExplainPlaybackViewModel LLJL() {
        return (ExplainPlaybackViewModel) this.c.getValue();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onUnBind() {
        super.onUnBind();
        IECExternalWidget iECExternalWidget = this.b;
        if (iECExternalWidget != null) {
            iECExternalWidget.onUnload();
        }
        this.b = null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExplainPlaybackMultiCardsPresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 153));
    }

    public final Map<String, String> LLJJL(String str) {
        JSONObject jSONObjectLIZJ;
        Serializable userInfo;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ExplainPlaybackFinalParams explainPlaybackFinalParams = LLJL().i;
        if (explainPlaybackFinalParams != null && (userInfo = explainPlaybackFinalParams.getUserInfo()) != null && (userInfo instanceof AuthorInfo)) {
            linkedHashMap.put("follow_status", String.valueOf(((AuthorInfo) userInfo).getFollowStatus()));
        }
        if (str != null && (jSONObjectLIZJ = C620250OEi.LIZJ(str)) != null) {
            linkedHashMap.putAll(StringExtensionsKt.toMap(jSONObjectLIZJ));
        }
        return linkedHashMap;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        FrameLayout frameLayout = (FrameLayout) getQuery().find(R.id.i2d).view();
        this.a = frameLayout;
        if (frameLayout != null) {
            frameLayout.setVisibility(0);
        }
        C2308241FGp.LIZ(LLJL(), C620230OEg.LIZ(getQContext()), new PropertyReference1Impl() { // from class: com.bytedance.android.livesdk.livecommerce.playback.multicards.ExplainPlaybackMultiCardsPresenter.onBind.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0OF1) obj).LJIIL;
            }
        }, new ALambdaS898S0100000_14(this, 107));
    }
}
