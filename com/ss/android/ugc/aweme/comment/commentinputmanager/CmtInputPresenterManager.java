package com.ss.android.ugc.aweme.comment.commentinputmanager;

import X.AbstractC1055280dSV;
import X.AbstractC1055520dSt;
import X.C1054990dS2;
import X.C1055130dSG;
import X.C1055140dSH;
import X.C1055150dSI;
import X.C1055160dSJ;
import X.C1055170dSK;
import X.C1055200dSN;
import X.C1055310dSY;
import X.InterfaceC1048240dH9;
import X.InterfaceC1049520dJD;
import X.InterfaceC1055830dTO;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.comment.commentinputmanager.presenter.ImagePresenter;
import com.ss.android.ugc.aweme.comment.commentinputmanager.presenter.PublishPresenter;
import com.ss.android.ugc.aweme.comment.commentinputmanager.presenter.VideoReplyPresenter;
import com.ss.android.ugc.aweme.comment.commentinputmanager.presenter.editText.EditTextPresenterV2;
import com.ss.android.ugc.aweme.comment.param.CommentInputParam;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CmtInputPresenterManager implements InterfaceC1048240dH9 {
    public final CommentInputParam a;
    public final InterfaceC1049520dJD b;
    public final List<AbstractC1055280dSV<? extends InterfaceC1055830dTO>> c;
    public C1055130dSG d;
    public final Lazy e;

    @Override // X.InterfaceC1048240dH9
    public final LifecycleOwner getPageLifecycleOwner() {
        CommentInputParam commentInputParam = this.a;
        if (commentInputParam.LIZIZ != null) {
            return commentInputParam.LIZ;
        }
        return commentInputParam.LIZ;
    }

    public CmtInputPresenterManager(CommentInputParam param, InterfaceC1049520dJD cmtInputManagerProxy) {
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(cmtInputManagerProxy, "cmtInputManagerProxy");
        this.a = param;
        this.b = cmtInputManagerProxy;
        this.c = new ArrayList();
        this.e = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(72));
    }

    public final void LIZ(View view, String tag) {
        AbstractC1055520dSt videoReplyPresenter;
        C1055130dSG c1055130dSG;
        CommentInputParam commentInputParam;
        Map<String, View> map;
        Object next;
        CommentInputParam commentInputParam2;
        Map<String, View> map2;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Iterator it = ((ArrayList) this.c).iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next2 = it.next();
            if (Intrinsics.areEqual(((AbstractC1055280dSV) next2).b, tag)) {
                if (next2 != null) {
                    Iterator it2 = ((ArrayList) this.c).iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            next = it2.next();
                            if (Intrinsics.areEqual(((AbstractC1055280dSV) next).b, tag)) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    AbstractC1055520dSt abstractC1055520dSt = (AbstractC1055520dSt) next;
                    if (abstractC1055520dSt != null) {
                        abstractC1055520dSt.onDestroy();
                        ((ArrayList) this.c).remove(abstractC1055520dSt);
                        C1055130dSG c1055130dSG2 = this.d;
                        if (c1055130dSG2 != null && (commentInputParam2 = c1055130dSG2.h) != null && (map2 = commentInputParam2.LJ) != null) {
                            map2.remove(tag);
                        }
                    }
                }
            }
        }
        Object value = this.e.getValue();
        C1055130dSG managerContext = this.d;
        Intrinsics.checkNotNull(managerContext);
        value.getClass();
        Intrinsics.checkNotNullParameter(managerContext, "managerContext");
        switch (tag.hashCode()) {
            case -1514920366:
                if (!tag.equals("commentInputManager_publish")) {
                    return;
                }
                videoReplyPresenter = new PublishPresenter(managerContext, tag);
                break;
            case -834306487:
                if (!tag.equals("commentInputManager_emoji")) {
                    return;
                }
                videoReplyPresenter = new C1055140dSH(managerContext, tag);
                break;
            case -830625954:
                if (!tag.equals("commentInputManager_image")) {
                    return;
                }
                videoReplyPresenter = new ImagePresenter(managerContext, tag);
                break;
            case -826682564:
                if (!tag.equals("commentInputManager_multi")) {
                    return;
                }
                videoReplyPresenter = new C1055310dSY(managerContext, tag);
                break;
            case -824296395:
                if (!tag.equals("commentInputManager_photo")) {
                    return;
                }
                videoReplyPresenter = new C1055200dSN(managerContext, tag);
                break;
            case -537241352:
                if (!tag.equals("commentInputManager_checker")) {
                    return;
                }
                videoReplyPresenter = new C1055170dSK(managerContext, tag);
                break;
            case -507768060:
                if (!tag.equals("commentInputManager_keyboard")) {
                    return;
                }
                videoReplyPresenter = new C1054990dS2(managerContext, tag);
                break;
            case -165469273:
                if (!tag.equals("commentInputManager_edit")) {
                    return;
                }
                videoReplyPresenter = new EditTextPresenterV2(managerContext, tag);
                break;
            case -165374940:
                if (!tag.equals("commentInputManager_hint")) {
                    return;
                }
                videoReplyPresenter = new C1055150dSI(managerContext, tag);
                break;
            case 665748752:
                if (!tag.equals("commentInputManager_at")) {
                    return;
                }
                videoReplyPresenter = new C1055160dSJ(managerContext, tag);
                break;
            case 1057042921:
                if (!tag.equals("commentInputManager_video_reply")) {
                    return;
                }
                videoReplyPresenter = new VideoReplyPresenter(managerContext, tag);
                break;
            default:
                return;
        }
        ((ArrayList) this.c).add(videoReplyPresenter);
        if (view == null || (c1055130dSG = this.d) == null || (commentInputParam = c1055130dSG.h) == null || (map = commentInputParam.LJ) == null) {
            return;
        }
        map.put(tag, view);
    }
}
