package com.ss.android.ugc.aweme.comment.param;

import X.AbstractC1055390dSg;
import X.C1054510dRG;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.comment.api.bravo.config.BravoInputConfig;
import com.ss.android.ugc.aweme.comment.api.bravo.config.FastEmojiConfig;
import com.ss.android.ugc.aweme.comment.input.ContentModelTAG;
import com.ss.android.ugc.aweme.comment.input.InputContent;
import com.ss.android.ugc.aweme.comment.input.TransformerType;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CommentInputParam {
    public final FragmentActivity LIZ;
    public final Fragment LIZIZ;
    public final AbstractC1055390dSg LIZJ;
    public CommentPublishScene LIZLLL;
    public final Map<String, View> LJ;
    public final C1054510dRG LJFF;
    public HintConfig LJI;
    public IDisableCommentStrategy LJII;
    public FastEmojiConfig LJIIIIZZ;
    public String LJIIIZ;
    public BravoInputConfig LJIIJ;
    public int LJIIJJI;
    public boolean LJIIL;
    public boolean LJIILIIL;
    public InputContent LJIILJJIL;
    public int LJIILL;
    public final TransformerType LJIILLIIL;
    public final ContentModelTAG LJIIZILJ;
    public boolean LJIJ;

    public final void setCustomKeyBoardTag(String str) {
        this.LJIIIZ = str;
    }

    public final void setDefaultInputContent(InputContent inputContent) {
        this.LJIILJJIL = inputContent;
    }

    public final void setHint(HintConfig hintConfig) {
        Intrinsics.checkNotNullParameter(hintConfig, "<set-?>");
        this.LJI = hintConfig;
    }

    public CommentInputParam(FragmentActivity activity, Fragment fragment, AbstractC1055390dSg dependency, CommentPublishScene publishScene) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(dependency, "dependency");
        Intrinsics.checkNotNullParameter(publishScene, "publishScene");
        this.LIZ = activity;
        this.LIZIZ = fragment;
        this.LIZJ = dependency;
        this.LIZLLL = publishScene;
        this.LJ = new LinkedHashMap();
        this.LJFF = new C1054510dRG();
        this.LJI = new HintConfig();
        this.LJIILIIL = true;
        this.LJIILL = -1;
        this.LJIILLIIL = TransformerType.DEFAULT;
        this.LJIIZILJ = ContentModelTAG.DEFAULT;
    }
}
