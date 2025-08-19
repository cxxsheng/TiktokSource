package com.ss.android.ugc.aweme.im.service.service;

import X.C1069070dok;
import X.C1069150dos;
import X.C1086920eHX;
import X.C1311390k7a;
import X.InterfaceC1082190e9u;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.comment.CommentActionParams;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.share.aweme.only.comment.ImCommentComponentProvider;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.shareplatform.social.SocialCoreModel;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;

/* loaded from: classes18.dex */
public interface IExternalContactService extends IImContactService {
    Pair<Boolean, Integer> LJJIIJ(QUIModule qUIModule, IMContact iMContact);

    void LJJIZ(CommentActionParams commentActionParams, ImCommentComponentProvider.SocialCoreModel socialCoreModel, C1069070dok c1069070dok, Function1 function1);

    void LJJJJIZL(InterfaceC1082190e9u interfaceC1082190e9u, String str);

    C1311390k7a LJJJLZIJ(FragmentActivity fragmentActivity);

    void LJJLIIIJLLLLLLLZ(C1086920eHX c1086920eHX, SocialCoreModel socialCoreModel, int i, String str, View view, RecyclerView recyclerView, QContext qContext, C1069150dos c1069150dos);

    @Override // com.ss.android.ugc.aweme.im.service.service.IImContactService
    /* synthetic */ void onBlockUserSuccessEvent();
}
