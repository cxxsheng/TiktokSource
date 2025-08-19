package com.ss.android.ugc.aweme.comment.input;

import X.C1058220dXF;
import X.InterfaceC1049920dJr;
import android.text.Editable;
import com.ss.android.ugc.aweme.comment.model.AudioModel;
import com.ss.android.ugc.aweme.comment.model.CameraCommentInputStruct;
import com.ss.android.ugc.aweme.comment.model.CommentGroupChatModel;
import com.ss.android.ugc.aweme.comment.model.ImageModel;
import com.ss.android.ugc.aweme.comment.model.VideoModel;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import java.util.List;

/* loaded from: classes18.dex */
public final class InputContent {
    public Editable LIZ;
    public String LIZIZ;
    public InterfaceC1049920dJr LIZJ;
    public boolean LIZLLL;
    public Emoji LJ;
    public List<ImageModel> LJFF;
    public VideoModel LJI;
    public AudioModel LJII;
    public CameraCommentInputStruct LJIIIIZZ;
    public CommentGroupChatModel LJIIIZ;
    public C1058220dXF LJIIJ;

    public final boolean LIZJ() {
        Editable editable = this.LIZ;
        if ((editable != null && editable.length() != 0) || LIZIZ()) {
            return false;
        }
        return true;
    }

    public final void LIZ() {
        LIZLLL(null);
        LJFF(null);
        VideoModel videoModel = this.LJI;
        this.LJI = null;
        InterfaceC1049920dJr interfaceC1049920dJr = this.LIZJ;
        if (interfaceC1049920dJr != null) {
            interfaceC1049920dJr.invoke(videoModel, null);
        }
        AudioModel audioModel = this.LJII;
        this.LJII = null;
        InterfaceC1049920dJr interfaceC1049920dJr2 = this.LIZJ;
        if (interfaceC1049920dJr2 != null) {
            interfaceC1049920dJr2.invoke(audioModel, null);
        }
        CameraCommentInputStruct cameraCommentInputStruct = this.LJIIIIZZ;
        this.LJIIIIZZ = null;
        InterfaceC1049920dJr interfaceC1049920dJr3 = this.LIZJ;
        if (interfaceC1049920dJr3 != null) {
            interfaceC1049920dJr3.invoke(cameraCommentInputStruct, null);
        }
        LJ(null);
    }

    public final boolean LIZIZ() {
        if (this.LJ != null) {
            return true;
        }
        List<ImageModel> list = this.LJFF;
        if ((list != null && !list.isEmpty()) || this.LJI != null || this.LJII != null || this.LJIIIIZZ != null || this.LJIIIZ != null) {
            return true;
        }
        return false;
    }

    public final void setText(Editable editable) {
        this.LIZ = editable;
    }

    public final void LIZLLL(Emoji emoji) {
        Emoji emoji2 = this.LJ;
        this.LJ = emoji;
        InterfaceC1049920dJr interfaceC1049920dJr = this.LIZJ;
        if (interfaceC1049920dJr != null) {
            interfaceC1049920dJr.invoke(emoji2, emoji);
        }
    }

    public final void LJ(CommentGroupChatModel commentGroupChatModel) {
        CommentGroupChatModel commentGroupChatModel2 = this.LJIIIZ;
        this.LJIIIZ = commentGroupChatModel;
        InterfaceC1049920dJr interfaceC1049920dJr = this.LIZJ;
        if (interfaceC1049920dJr != null) {
            interfaceC1049920dJr.invoke(commentGroupChatModel2, commentGroupChatModel);
        }
    }

    public final void LJFF(List<ImageModel> list) {
        boolean z = false;
        if (list != null && list.size() > 1) {
            z = true;
        }
        this.LIZLLL = z;
        List<ImageModel> list2 = this.LJFF;
        this.LJFF = list;
        InterfaceC1049920dJr interfaceC1049920dJr = this.LIZJ;
        if (interfaceC1049920dJr != null) {
            interfaceC1049920dJr.invoke(list2, list);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LJI(InputContent inputContent, Emoji emoji, List list, VideoModel videoModel, AudioModel audioModel, CameraCommentInputStruct cameraCommentInputStruct, CommentGroupChatModel commentGroupChatModel, int i) {
        if ((i & 1) != 0) {
            emoji = null;
        }
        if ((i & 2) != 0) {
            list = null;
        }
        if ((i & 4) != 0) {
            videoModel = null;
        }
        if ((i & 8) != 0) {
            audioModel = null;
        }
        if ((i & 16) != 0) {
            cameraCommentInputStruct = null;
        }
        if ((i & 32) != 0) {
            commentGroupChatModel = null;
        }
        inputContent.LIZLLL(emoji);
        inputContent.LJFF(list);
        VideoModel videoModel2 = inputContent.LJI;
        inputContent.LJI = videoModel;
        InterfaceC1049920dJr interfaceC1049920dJr = inputContent.LIZJ;
        if (interfaceC1049920dJr != null) {
            interfaceC1049920dJr.invoke(videoModel2, videoModel);
        }
        AudioModel audioModel2 = inputContent.LJII;
        inputContent.LJII = audioModel;
        InterfaceC1049920dJr interfaceC1049920dJr2 = inputContent.LIZJ;
        if (interfaceC1049920dJr2 != null) {
            interfaceC1049920dJr2.invoke(audioModel2, audioModel);
        }
        CameraCommentInputStruct cameraCommentInputStruct2 = inputContent.LJIIIIZZ;
        inputContent.LJIIIIZZ = cameraCommentInputStruct;
        InterfaceC1049920dJr interfaceC1049920dJr3 = inputContent.LIZJ;
        if (interfaceC1049920dJr3 != null) {
            interfaceC1049920dJr3.invoke(cameraCommentInputStruct2, cameraCommentInputStruct);
        }
        inputContent.LJ(commentGroupChatModel);
    }
}
