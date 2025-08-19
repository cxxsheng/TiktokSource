package com.ss.android.ugc.aweme.comment.input;

import X.C1046840dEt;
import X.InterfaceC1051350dMA;
import X.InterfaceC1055830dTO;
import android.text.Editable;
import android.view.View;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.comment.commentinputmanager.CommentInputManager;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.model.CameraCommentInputStruct;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.services.ICmtInputManagerParam;
import com.ss.android.ugc.aweme.comment.statistics.CommentMobParameters;
import com.ss.android.ugc.aweme.keyboard.KeyboardFragment;
import com.ss.android.ugc.aweme.profile.model.User;

/* loaded from: classes18.dex */
public interface ICommentInputManager {

    public static final class DefaultImpls {
    }

    void K7(CommentMobParameters commentMobParameters);

    void LIZ(InterfaceC1051350dMA interfaceC1051350dMA);

    void LIZIZ(String str);

    CommentInputManager LIZJ(InterfaceC1055830dTO interfaceC1055830dTO);

    void LIZLLL(int i);

    void LJ();

    void LJFF(CameraCommentInputStruct cameraCommentInputStruct);

    void LJI(View.OnClickListener onClickListener, AvatarImageView avatarImageView);

    void LJII(String str, CommentMobParameters commentMobParameters, C1046840dEt c1046840dEt);

    KeyboardFragment LJIIIIZZ(CommentColorMode commentColorMode, boolean z);

    void LJIIIZ(User user, CommentMobParameters commentMobParameters);

    CommentInputManager LJIIJ(View view, String str);

    CommentInputManager LJIIJJI(String str);

    void LJIIL(User user, CommentMobParameters commentMobParameters);

    void LJIILIIL(Editable editable);

    CommentInputManager LJIILJJIL();

    CommentInputManager LJIILL(ICmtInputManagerParam iCmtInputManagerParam);

    CommentInputManager LJIILLIIL();

    void X9(String str, String str2, String str3, String str4);

    CommentInputManager build();

    void destroy();

    void t(Comment comment);
}
