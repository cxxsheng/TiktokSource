package com.bytedance.android.window.shop.home.tab.presenter;

import X.C608730NnQ;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.android.window.shop.holder.presenter.ECWindowHolderBaseFragmentPresenter;
import com.bytedance.android.window.shop.home.viewmodel.ECWindowViewModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public class ECWindowVideoCardPresenter extends ECWindowHolderBaseFragmentPresenter implements View.OnClickListener {
    public final Lazy d;
    public C608730NnQ e;
    public final Lazy f;

    public final String LLJLILLLLZIIL() {
        C608730NnQ c608730NnQ = this.e;
        if (c608730NnQ != null) {
            return String.valueOf(c608730NnQ.j);
        }
        return "";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECWindowVideoCardPresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 747));
        this.f = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(481));
    }

    public final void LLJLLL(boolean z) {
        String string;
        String str;
        ECWindowViewModel eCWindowViewModelLLJJL = LLJJL();
        Pair<String, String>[] pairArr = new Pair[5];
        pairArr[0] = TuplesKt.to("EVENT_ORIGIN_FEATURE", "TEMAI");
        pairArr[1] = TuplesKt.to("entrance_location", LLJJL().i.getEntranceLocation());
        Integer followStatus = LLJJL().i.getFollowStatus();
        if (followStatus == null || (string = followStatus.toString()) == null) {
            string = "";
        }
        pairArr[2] = TuplesKt.to("follow_status", string);
        pairArr[3] = TuplesKt.to("card_type", LLJLILLLLZIIL());
        if (z) {
            str = "102";
        } else {
            str = "100";
        }
        pairArr[4] = TuplesKt.to("click_type", str);
        eCWindowViewModelLLJJL.doEventAction("window_video_card_click", pairArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x0335  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0357  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0359  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x035d  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x039a  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0302  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x030a  */
    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBind(com.ss.android.ugc.aweme.kiwi.model.QModel r25) {
        /*
            Method dump skipped, instructions count: 945
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.window.shop.home.tab.presenter.ECWindowVideoCardPresenter.onBind(com.ss.android.ugc.aweme.kiwi.model.QModel):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x02ad  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x02d1  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onClick(android.view.View r28) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 871
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.window.shop.home.tab.presenter.ECWindowVideoCardPresenter.onClick(android.view.View):void");
    }
}
