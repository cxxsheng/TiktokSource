package com.ss.android.ugc.aweme.sharefeed.dialog.sharepanelmodel;

import X.AbstractC1069060doj;
import X.C1065070diI;
import X.C1069070dok;
import X.C512020Jvp;
import androidx.fragment.app.DialogFragment;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.share.viewmodel.SocialIMViewModel;
import com.ss.android.ugc.aweme.shareplatform.root.SharePanelModel;
import java.util.List;
import kotlin.jvm.internal.ALambdaS497S0200000_24;
import kotlin.jvm.internal.ALambdaS888S0100000_4;

/* loaded from: classes18.dex */
public final class ModelWithSocialPresenter extends QPresenter {
    public final boolean a;

    public ModelWithSocialPresenter() {
        this(true);
    }

    public ModelWithSocialPresenter(boolean z) {
        this.a = z;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        AbstractC1069060doj abstractC1069060doj;
        DialogFragment dialogFragment;
        MutableLiveData<List<IMContact>> mutableLiveData;
        MutableLiveData<Boolean> mutableLiveData2;
        if ((qModel instanceof SharePanelModel) && (abstractC1069060doj = ((C1069070dok) qModel).l) != null && (dialogFragment = abstractC1069060doj.LIZLLL) != null) {
            C1069070dok c1069070dok = (C1069070dok) qModel;
            SocialIMViewModel socialIMViewModel = (SocialIMViewModel) C1065070diI.LIZ(c1069070dok, SocialIMViewModel.class, null);
            if (socialIMViewModel != null && (mutableLiveData2 = socialIMViewModel.a) != null) {
                mutableLiveData2.observe(dialogFragment, new C512020Jvp(new ALambdaS497S0200000_24(this, qModel, 165)));
            }
            SocialIMViewModel socialIMViewModel2 = (SocialIMViewModel) C1065070diI.LIZ(c1069070dok, SocialIMViewModel.class, null);
            if (socialIMViewModel2 != null && (mutableLiveData = socialIMViewModel2.e) != null) {
                mutableLiveData.observe(dialogFragment, new C512020Jvp(new ALambdaS888S0100000_4(qModel, 689)));
            }
        }
    }
}
