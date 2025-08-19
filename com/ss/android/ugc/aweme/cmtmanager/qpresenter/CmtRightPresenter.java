package com.ss.android.ugc.aweme.cmtmanager.qpresenter;

import X.AbstractC1049180dIf;
import X.C05CN;
import X.C1043270d98;
import X.C1043750d9u;
import X.C1046150dDm;
import X.C1046170dDo;
import X.C10W6;
import X.C832270We6;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS23S0300000_22;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.cmtmanager.qmodel.CmtModel;
import com.ss.android.ugc.aweme.cmtmanager.ui.MoreSelectView;
import com.ss.android.ugc.aweme.comment.experiment.CommentLargeFontFitPhaseThreeExp;
import com.ss.android.ugc.aweme.comment.ui.commentlist.CommentListStatus;
import com.ss.android.ugc.aweme.common.ui.DoubleCheckDialog;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.ArrayList;
import kotlin.jvm.internal.ALambdaS497S0200000_24;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CmtRightPresenter extends AbstractC1049180dIf {
    public static void LJJIJIL(int i, CmtModel cmtModel) {
        CommentListStatus commentListStatus;
        MutableLiveData<Integer> mutableLiveData;
        MutableLiveData<Integer> mutableLiveData2;
        C1043750d9u c1043750d9u;
        MutableLiveData<C1043270d98> mutableLiveData3;
        C1043270d98 value;
        C1046170dDo c1046170dDo = cmtModel.a;
        if (c1046170dDo != null && (c1043750d9u = c1046170dDo.LIZ) != null && (mutableLiveData3 = c1043750d9u.d) != null && (value = mutableLiveData3.getValue()) != null) {
            commentListStatus = value.LIZ;
        } else {
            commentListStatus = null;
        }
        if (commentListStatus == CommentListStatus.LOADING) {
            return;
        }
        if (i != 0) {
            if (i == 1) {
                C1046170dDo c1046170dDo2 = cmtModel.a;
                if (c1046170dDo2 != null && (mutableLiveData2 = c1046170dDo2.LIZIZ) != null) {
                    mutableLiveData2.setValue(1);
                }
                C1046150dDm.LIZ(cmtModel, "more_choice");
                return;
            }
            return;
        }
        C1046170dDo c1046170dDo3 = cmtModel.a;
        if (c1046170dDo3 != null && (mutableLiveData = c1046170dDo3.LIZIZ) != null) {
            mutableLiveData.setValue(0);
        }
        C1046150dDm.LIZ(cmtModel, "cancel_more_choice");
    }

    @Override // X.AbstractC1049180dIf
    public final void LJJIJ(LifecycleOwner lifecycleOwner, CmtModel modelSnapshot) {
        C1046170dDo c1046170dDo;
        MutableLiveData<Integer> mutableLiveData;
        C1046170dDo c1046170dDo2;
        MutableLiveData<Integer> mutableLiveData2;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(modelSnapshot, "modelSnapshot");
        CmtModel cmtModel = this.h;
        if (cmtModel != null && (c1046170dDo2 = cmtModel.a) != null && (mutableLiveData2 = c1046170dDo2.LJIIJJI) != null) {
            mutableLiveData2.observe(lifecycleOwner, new C05CN(new ALambdaS906S0100000_22(this, 348)));
        }
        CmtModel cmtModel2 = this.h;
        if (cmtModel2 != null && (c1046170dDo = cmtModel2.a) != null && (mutableLiveData = c1046170dDo.LIZIZ) != null) {
            mutableLiveData.observe(lifecycleOwner, new C05CN(new ALambdaS497S0200000_24(this, modelSnapshot, 22)));
        }
    }

    @Override // X.AbstractC1049180dIf
    public final void LJJIJIIJIL(CmtModel model, View view) {
        User author;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(view, "view");
        TextView textView = (TextView) getQuery().LJIIJ(R.id.rku).LJJIJIL();
        Aweme aweme = model.c;
        if (aweme != null) {
            author = aweme.getAuthor();
        } else {
            author = null;
        }
        if (C10W6.LJIL(author)) {
            textView.setVisibility(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS16S0200000_2(this, model, 363));
        } else {
            textView.setVisibility(8);
        }
        if (CommentLargeFontFitPhaseThreeExp.LIZ()) {
            textView.setTextSize(2, 15.0f);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getQuery().LJIIJ(R.id.btn_cancel).LJJIJIL(), new ACListenerS16S0200000_2(this, model, 364));
        MoreSelectView moreSelectView = (MoreSelectView) getQuery().LJIIJ(R.id.hgl).LJJIJIL();
        ArrayList arrayList = new ArrayList();
        arrayList.add(C832270We6.LIZ(new ALambdaS908S0100000_24(this, 131)));
        arrayList.add(C832270We6.LIZ(new ALambdaS908S0100000_24(this, 132)));
        DoubleCheckDialog doubleCheckDialog = new DoubleCheckDialog(getQContext().activity());
        doubleCheckDialog.bindView(arrayList, new ALambdaS497S0200000_24(this, doubleCheckDialog, 23));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(moreSelectView, new ACListenerS23S0300000_22(this, moreSelectView, doubleCheckDialog, 4));
    }
}
