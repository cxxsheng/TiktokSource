package com.ss.android.ugc.aweme.comment.commentinputmanager;

import X.AbstractC1055280dSV;
import X.AbstractC1055520dSt;
import X.C1041280d5v;
import X.C1041300d5x;
import X.C1042830d8Q;
import X.C1045850dDI;
import X.C1049600dJL;
import X.C1052020dNF;
import X.C1052540dO5;
import X.C1052590dOA;
import X.C1053000dOp;
import X.C1053220dPB;
import X.C1054330dQy;
import X.C1054350dR0;
import X.C1054440dR9;
import X.C1054510dRG;
import X.C1055130dSG;
import X.C1055180dSL;
import X.C1055220dSP;
import X.C1055300dSX;
import X.C1055370dSe;
import X.C1055430dSk;
import X.C1055440dSl;
import X.InterfaceC1049520dJD;
import X.InterfaceC1049920dJr;
import X.InterfaceC1051110dLm;
import X.InterfaceC1051350dMA;
import X.InterfaceC1052840dOZ;
import X.InterfaceC1054240dQp;
import X.InterfaceC1054380dR3;
import X.InterfaceC1055400dSh;
import X.InterfaceC1055490dSq;
import X.InterfaceC1055610dT2;
import X.InterfaceC1055620dT3;
import X.InterfaceC1055630dT4;
import X.InterfaceC1055670dT8;
import X.InterfaceC1055710dTC;
import X.InterfaceC1055740dTF;
import X.InterfaceC1055830dTO;
import Y.ACListenerS33S0200000_20;
import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.common.collect.HashBiMap;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.api.IHomepageService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.experiment.CommentFixCameraReplySettings;
import com.ss.android.ugc.aweme.comment.experiment.CommentTimeSpanFixSetting;
import com.ss.android.ugc.aweme.comment.input.InputContent;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentConfigStruct;
import com.ss.android.ugc.aweme.comment.model.CommentGroupChatModel;
import com.ss.android.ugc.aweme.comment.param.CommentInputParam;
import com.ss.android.ugc.aweme.comment.param.CommentListScene;
import com.ss.android.ugc.aweme.comment.param.CommentPublishScene;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.services.ICmtInputManagerParam;
import com.ss.android.ugc.aweme.comment.services.OnKeyBoardService;
import com.ss.android.ugc.aweme.comment.statistics.CommentMobParameters;
import com.ss.android.ugc.aweme.comment.statistics.SupportedCmtTrackChainEvents;
import com.ss.android.ugc.aweme.comment.ui.InputFunctionConfig;
import com.ss.android.ugc.aweme.comment.viewmodel.CommentColorViewModel;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.detail.ui.FadeImageView;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceImpl;
import com.ss.android.ugc.aweme.emoji.service.IEmojiService;
import com.ss.android.ugc.aweme.keyboard.KeyboardFragment;
import com.ss.android.ugc.aweme.monitor.Business;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.service.HomepageCommonService;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS137S0110000_24;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes18.dex */
public final class CommentInputManager implements InterfaceC1049520dJD {
    public final CmtInputPresenterManager LIZ;
    public final C1055130dSG LIZIZ;
    public final CommentInputParam LIZJ;
    public final Lazy LIZLLL;

    @Override // X.InterfaceC1049520dJD
    public final C1055130dSG yd() {
        return this.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.comment.input.ICommentInputManager
    public final void LJ() {
        p5(true);
    }

    @Override // X.InterfaceC1049520dJD
    public final Boolean Ad() {
        C1055130dSG c1055130dSG = this.LIZIZ;
        if (c1055130dSG != null) {
            return c1055130dSG.s;
        }
        return null;
    }

    @Override // X.InterfaceC1049520dJD
    public final boolean C4() {
        InterfaceC1055670dT8 interfaceC1055670dT8;
        C1055130dSG c1055130dSG = this.LIZIZ;
        if (c1055130dSG != null && (interfaceC1055670dT8 = c1055130dSG.D) != null) {
            interfaceC1055670dT8.C4();
            return false;
        }
        return false;
    }

    @Override // X.InterfaceC1049520dJD
    public final C1054510dRG Cd() {
        CommentInputParam commentInputParam = this.LIZJ;
        if (commentInputParam != null) {
            return commentInputParam.LJFF;
        }
        return null;
    }

    @Override // X.InterfaceC1049520dJD
    public final Fragment Jd() {
        InterfaceC1055400dSh interfaceC1055400dSh;
        C1055130dSG c1055130dSG = this.LIZIZ;
        if (c1055130dSG != null && (interfaceC1055400dSh = c1055130dSG.C) != null) {
            return interfaceC1055400dSh.nr0();
        }
        return null;
    }

    @Override // X.InterfaceC1049520dJD
    public final InputContent Na() {
        C1055130dSG c1055130dSG = this.LIZIZ;
        if (c1055130dSG != null) {
            return c1055130dSG.u;
        }
        return null;
    }

    @Override // X.InterfaceC1049520dJD
    public final boolean Y9() {
        InterfaceC1051110dLm interfaceC1051110dLm;
        C1055130dSG c1055130dSG = this.LIZIZ;
        if (c1055130dSG != null && (interfaceC1051110dLm = c1055130dSG.w) != null) {
            return interfaceC1051110dLm.Y9();
        }
        return false;
    }

    @Override // X.InterfaceC1049520dJD
    public final Context getContext() {
        C1055130dSG c1055130dSG = this.LIZIZ;
        if (c1055130dSG != null) {
            return c1055130dSG.getContext();
        }
        return null;
    }

    @Override // X.InterfaceC1049520dJD
    public final CommentRoot<?> getGroup() {
        C1055130dSG c1055130dSG = this.LIZIZ;
        if (c1055130dSG != null) {
            return c1055130dSG.LJIIJJI();
        }
        return null;
    }

    @Override // X.InterfaceC1049520dJD
    public final InputFunctionConfig getInputConfig() {
        C1055130dSG c1055130dSG = this.LIZIZ;
        if (c1055130dSG != null) {
            return c1055130dSG.LJIIIIZZ();
        }
        return null;
    }

    @Override // X.InterfaceC1049520dJD
    public final Comment getReplyComment() {
        C1055130dSG c1055130dSG = this.LIZIZ;
        if (c1055130dSG != null) {
            return c1055130dSG.LJIIJ();
        }
        return null;
    }

    @Override // X.InterfaceC1049520dJD
    public final boolean m3() {
        InterfaceC1055740dTF interfaceC1055740dTF;
        C1055130dSG c1055130dSG = this.LIZIZ;
        if (c1055130dSG != null && (interfaceC1055740dTF = c1055130dSG.y) != null) {
            return interfaceC1055740dTF.m3();
        }
        return false;
    }

    @Override // X.InterfaceC1049520dJD
    public final C1049600dJL md() {
        InterfaceC1055670dT8 interfaceC1055670dT8;
        C1055130dSG c1055130dSG = this.LIZIZ;
        if (c1055130dSG != null && (interfaceC1055670dT8 = c1055130dSG.D) != null) {
            return interfaceC1055670dT8.md();
        }
        return null;
    }

    @Override // X.InterfaceC1049520dJD
    public final void rd() {
        InterfaceC1055740dTF interfaceC1055740dTF;
        C1055130dSG c1055130dSG = this.LIZIZ;
        if (c1055130dSG != null && (interfaceC1055740dTF = c1055130dSG.y) != null) {
            interfaceC1055740dTF.zg1();
        }
    }

    @Override // X.InterfaceC1049520dJD
    public final Boolean xd() {
        C1055130dSG c1055130dSG = this.LIZIZ;
        if (c1055130dSG != null) {
            return c1055130dSG.f2863t;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.comment.input.ICommentInputManager
    public final void destroy() {
        CmtInputPresenterManager cmtInputPresenterManager = this.LIZ;
        if (cmtInputPresenterManager != null) {
            Iterator it = ((ArrayList) cmtInputPresenterManager.c).iterator();
            while (it.hasNext()) {
                ((AbstractC1055520dSt) it.next()).onDestroy();
            }
        }
    }

    @Override // X.InterfaceC1049520dJD
    public final String getEnterFrom() {
        C1054510dRG c1054510dRGLJIIIZ;
        String str;
        C1055130dSG c1055130dSG = this.LIZIZ;
        if (c1055130dSG == null || (c1054510dRGLJIIIZ = c1055130dSG.LJIIIZ()) == null || (str = c1054510dRGLJIIIZ.LIZ) == null) {
            return "";
        }
        return str;
    }

    @Override // X.InterfaceC1049520dJD
    public final boolean sd() {
        Integer numLJFF;
        C1055130dSG c1055130dSG = this.LIZIZ;
        if (c1055130dSG == null || (numLJFF = c1055130dSG.LJFF()) == null || numLJFF.intValue() != 20) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1049520dJD
    public final void td() {
        InterfaceC1055670dT8 interfaceC1055670dT8;
        InterfaceC1055710dTC interfaceC1055710dTC;
        C1055130dSG c1055130dSG = this.LIZIZ;
        if (c1055130dSG != null && (interfaceC1055710dTC = c1055130dSG.z) != null) {
            interfaceC1055710dTC.nt0();
        }
        C1055130dSG c1055130dSG2 = this.LIZIZ;
        if (c1055130dSG2 != null && (interfaceC1055670dT8 = c1055130dSG2.D) != null) {
            interfaceC1055670dT8.ak0();
        }
    }

    @Override // X.InterfaceC1049520dJD
    public final void wd() {
        InterfaceC1055490dSq interfaceC1055490dSq;
        CharSequence charSequenceFy0;
        C1055130dSG c1055130dSG = this.LIZIZ;
        if (c1055130dSG != null && (interfaceC1055490dSq = c1055130dSG.x) != null) {
            InterfaceC1055630dT4 interfaceC1055630dT4 = c1055130dSG.A;
            if (interfaceC1055630dT4 != null) {
                charSequenceFy0 = interfaceC1055630dT4.fy0(true);
            } else {
                charSequenceFy0 = null;
            }
            interfaceC1055490dSq.DY(String.valueOf(charSequenceFy0));
        }
    }

    @Override // X.InterfaceC1049520dJD
    public final void Hd() {
        String strLJII;
        C1054330dQy c1054330dQy = (C1054330dQy) this.LIZLLL.getValue();
        C1055130dSG c1055130dSG = this.LIZIZ;
        String cid = null;
        if (c1055130dSG != null) {
            strLJII = c1055130dSG.LJII();
        } else {
            strLJII = null;
        }
        Comment replyComment = getReplyComment();
        if (replyComment != null) {
            cid = replyComment.getCid();
        }
        c1054330dQy.LIZIZ(strLJII, cid, true);
    }

    @Override // com.ss.android.ugc.aweme.comment.input.ICommentInputManager
    public final CommentInputManager LJIILJJIL() {
        CmtInputPresenterManager cmtInputPresenterManager = this.LIZ;
        if (cmtInputPresenterManager != null) {
            Iterator<String> it = ((C1055370dSe) cmtInputPresenterManager.e.getValue()).LIZ.iterator();
            while (it.hasNext()) {
                cmtInputPresenterManager.LIZ(null, it.next());
            }
        }
        return this;
    }

    @Override // com.ss.android.ugc.aweme.comment.input.ICommentInputManager
    public final CommentInputManager LJIILLIIL() {
        CmtInputPresenterManager cmtInputPresenterManager = this.LIZ;
        if (cmtInputPresenterManager != null) {
            Iterator<String> it = ((C1055370dSe) cmtInputPresenterManager.e.getValue()).LIZIZ.iterator();
            while (it.hasNext()) {
                cmtInputPresenterManager.LIZ(null, it.next());
            }
        }
        return this;
    }

    @Override // com.ss.android.ugc.aweme.comment.input.ICommentInputManager
    public final CommentInputManager build() {
        final CmtInputPresenterManager cmtInputPresenterManager = this.LIZ;
        if (cmtInputPresenterManager != null) {
            cmtInputPresenterManager.getPageLifecycleOwner().getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0dSZ
                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    if (event == Lifecycle.Event.ON_DESTROY) {
                        onDestroy();
                        return;
                    }
                    if (event == Lifecycle.Event.ON_START) {
                        onStart();
                        return;
                    }
                    if (event == Lifecycle.Event.ON_RESUME) {
                        onResume();
                    } else if (event == Lifecycle.Event.ON_STOP) {
                        onStop();
                    } else if (event == Lifecycle.Event.ON_PAUSE) {
                        onPause();
                    }
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
                public final void onPause() {
                    Iterator<AbstractC1055280dSV<? extends InterfaceC1055830dTO>> it = cmtInputPresenterManager.c.iterator();
                    while (it.hasNext()) {
                        it.next().LIZIZ();
                    }
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
                public final void onResume() {
                    Iterator<AbstractC1055280dSV<? extends InterfaceC1055830dTO>> it = cmtInputPresenterManager.c.iterator();
                    while (it.hasNext()) {
                        it.next().onResume();
                    }
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_START)
                public final void onStart() {
                    Iterator<AbstractC1055280dSV<? extends InterfaceC1055830dTO>> it = cmtInputPresenterManager.c.iterator();
                    while (it.hasNext()) {
                        it.next().getClass();
                    }
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
                public final void onStop() {
                    Iterator<AbstractC1055280dSV<? extends InterfaceC1055830dTO>> it = cmtInputPresenterManager.c.iterator();
                    while (it.hasNext()) {
                        it.next().getClass();
                    }
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                public final void onDestroy() {
                    if (C213500lG.LIZ == 1) {
                        cmtInputPresenterManager.getPageLifecycleOwner().getLifecycle().removeObserver(this);
                    }
                    Iterator it = ((ArrayList) cmtInputPresenterManager.c).iterator();
                    while (it.hasNext()) {
                        ((AbstractC1055520dSt) it.next()).onDestroy();
                    }
                }
            });
            Iterator it = ((ArrayList) cmtInputPresenterManager.c).iterator();
            while (it.hasNext()) {
                AbstractC1055280dSV abstractC1055280dSV = (AbstractC1055280dSV) it.next();
                if (abstractC1055280dSV.e.LIZ(abstractC1055280dSV.b) != null) {
                    C1055440dSl viewFinder = abstractC1055280dSV.e;
                    Intrinsics.checkNotNullParameter(viewFinder, "viewFinder");
                    abstractC1055280dSV.getClass();
                    abstractC1055280dSV.LIZLLL(viewFinder);
                }
                abstractC1055280dSV.LIZJ();
            }
        }
        return this;
    }

    @Override // X.InterfaceC1049520dJD
    public final void Dd(Boolean bool) {
        C1055130dSG c1055130dSG = this.LIZIZ;
        if (c1055130dSG != null) {
            c1055130dSG.f2863t = bool;
        }
    }

    @Override // X.InterfaceC1049520dJD
    public final void Ed(Boolean bool) {
        C1055130dSG c1055130dSG = this.LIZIZ;
        if (c1055130dSG != null) {
            c1055130dSG.s = bool;
        }
    }

    @Override // X.InterfaceC1049520dJD
    public final void od(CommentConfigStruct commentConfigStruct) {
        C1055130dSG c1055130dSG = this.LIZIZ;
        if (c1055130dSG != null) {
            c1055130dSG.v = commentConfigStruct;
        }
    }

    @Override // X.InterfaceC1049520dJD
    public final void pd(int i) {
        C1055130dSG c1055130dSG = this.LIZIZ;
        if (c1055130dSG != null) {
            c1055130dSG.H = i;
        }
    }

    @Override // X.InterfaceC1049520dJD
    public final void Ea(int i) {
        InterfaceC1054380dR3 interfaceC1054380dR3;
        C1055130dSG c1055130dSG = this.LIZIZ;
        if (c1055130dSG != null && (interfaceC1054380dR3 = c1055130dSG.E) != null) {
            interfaceC1054380dR3.Ea(i);
        }
    }

    @Override // X.InterfaceC1049520dJD
    public final void Gb(boolean z) {
        InterfaceC1055620dT3 interfaceC1055620dT3;
        C1055130dSG c1055130dSG = this.LIZIZ;
        if (c1055130dSG != null && (interfaceC1055620dT3 = c1055130dSG.F) != null) {
            interfaceC1055620dT3.Gb(z);
        }
    }

    @Override // X.InterfaceC1049520dJD
    public final void Id(VideoCommentPageParam videoCommentPageParam) {
        InterfaceC1055620dT3 interfaceC1055620dT3;
        C1055130dSG c1055130dSG = this.LIZIZ;
        if (c1055130dSG != null && (interfaceC1055620dT3 = c1055130dSG.F) != null) {
            interfaceC1055620dT3.Zf1("comment_press", true, videoCommentPageParam);
        }
    }

    @Override // com.ss.android.ugc.aweme.comment.input.ICommentInputManager
    public final void K7(CommentMobParameters commentMobParameters) {
        InterfaceC1055400dSh interfaceC1055400dSh;
        C1055130dSG c1055130dSG = this.LIZIZ;
        if (c1055130dSG != null && (interfaceC1055400dSh = c1055130dSG.C) != null) {
            interfaceC1055400dSh.K7(commentMobParameters);
        }
    }

    @Override // X.InterfaceC1049520dJD
    public final void Kd(InputContent inputContent) {
        InterfaceC1055490dSq interfaceC1055490dSq;
        C1055130dSG c1055130dSG = this.LIZIZ;
        if (c1055130dSG != null && (interfaceC1055490dSq = c1055130dSG.x) != null) {
            interfaceC1055490dSq.u4(inputContent);
        }
    }

    public final void LJIJ(int i) {
        C1055130dSG c1055130dSG;
        InputFunctionConfig inputFunctionConfigLJIIIIZZ;
        if (i > 0 && (c1055130dSG = this.LIZIZ) != null && (inputFunctionConfigLJIIIIZZ = c1055130dSG.LJIIIIZZ()) != null) {
            inputFunctionConfigLJIIIIZZ.setInputMaxWordCount(i);
        }
    }

    public final void LJIJI(CommentPublishScene scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        CommentInputParam commentInputParam = this.LIZJ;
        if (commentInputParam != null) {
            commentInputParam.LIZLLL = scene;
        }
    }

    @Override // X.InterfaceC1049520dJD
    public final void O7(boolean z) {
        InterfaceC1055490dSq interfaceC1055490dSq;
        C1055130dSG c1055130dSG = this.LIZIZ;
        if (c1055130dSG != null && (interfaceC1055490dSq = c1055130dSG.x) != null) {
            interfaceC1055490dSq.O7(z);
        }
    }

    @Override // X.InterfaceC1049520dJD
    public final void u4(InputContent inputContent) {
        InterfaceC1055490dSq interfaceC1055490dSq;
        C1055130dSG c1055130dSG = this.LIZIZ;
        if (c1055130dSG != null && (interfaceC1055490dSq = c1055130dSG.x) != null) {
            interfaceC1055490dSq.u4(inputContent);
        }
    }

    @Override // X.InterfaceC1049520dJD
    public final void zd(InterfaceC1054240dQp interfaceC1054240dQp) {
        C1055130dSG c1055130dSG = this.LIZIZ;
        if (c1055130dSG != null) {
            c1055130dSG.r = Integer.valueOf(interfaceC1054240dQp.LIZ());
        }
    }

    @Override // com.ss.android.ugc.aweme.comment.input.ICommentInputManager
    public final void LIZ(InterfaceC1051350dMA node) {
        C1054510dRG c1054510dRG;
        Intrinsics.checkNotNullParameter(node, "node");
        CommentInputParam commentInputParam = this.LIZJ;
        if (commentInputParam != null && (c1054510dRG = commentInputParam.LJFF) != null) {
            c1054510dRG.LIZ(node);
        }
    }

    @Override // com.ss.android.ugc.aweme.comment.input.ICommentInputManager
    public final void LIZIZ(String text) {
        C1055130dSG c1055130dSG;
        InputFunctionConfig inputFunctionConfigLJIIIIZZ;
        Intrinsics.checkNotNullParameter(text, "text");
        if (text.length() > 0 && (c1055130dSG = this.LIZIZ) != null && (inputFunctionConfigLJIIIIZZ = c1055130dSG.LJIIIIZZ()) != null) {
            inputFunctionConfigLJIIIIZZ.setPublishBtnText(text);
        }
    }

    @Override // com.ss.android.ugc.aweme.comment.input.ICommentInputManager
    public final void LJIILIIL(Editable comment) {
        InterfaceC1055490dSq interfaceC1055490dSq;
        Intrinsics.checkNotNullParameter(comment, "comment");
        C1055130dSG c1055130dSG = this.LIZIZ;
        if (c1055130dSG != null && (interfaceC1055490dSq = c1055130dSG.x) != null) {
            interfaceC1055490dSq.dG0(comment);
        }
    }

    @Override // com.ss.android.ugc.aweme.comment.input.ICommentInputManager
    public final CommentInputManager LJIILL(ICmtInputManagerParam inputManagerParamChange) {
        Intrinsics.checkNotNullParameter(inputManagerParamChange, "inputManagerParamChange");
        C1055130dSG c1055130dSG = this.LIZIZ;
        CommentInputParam commentInputParam = null;
        if (c1055130dSG != null && c1055130dSG.h != null) {
            if (c1055130dSG != null) {
                commentInputParam = c1055130dSG.h;
            }
            inputManagerParamChange.updateParam(commentInputParam);
        }
        return this;
    }

    @Override // X.InterfaceC1049520dJD
    public final void p5(boolean z) {
        CmtInputPresenterManager cmtInputPresenterManager = this.LIZ;
        if (cmtInputPresenterManager != null) {
            Iterator it = ((ArrayList) cmtInputPresenterManager.c).iterator();
            while (it.hasNext()) {
                ((AbstractC1055280dSV) it.next()).LJI(z);
            }
        }
    }

    @Override // X.InterfaceC1049520dJD
    public final void pc(FadeImageView fadeImageView) {
        InterfaceC1055620dT3 interfaceC1055620dT3;
        if (this.LIZIZ == null) {
            return;
        }
        LJIIJ(fadeImageView, "commentInputManager_video_reply");
        C1055130dSG c1055130dSG = this.LIZIZ;
        if (c1055130dSG != null && (interfaceC1055620dT3 = c1055130dSG.F) != null) {
            interfaceC1055620dT3.pc(fadeImageView);
        }
    }

    @Override // X.InterfaceC1049520dJD
    public final void qd(InputContent inputContent) {
        final C1055130dSG c1055130dSG = this.LIZIZ;
        if (c1055130dSG != null) {
            if (inputContent == null) {
                inputContent = new InputContent();
            }
            c1055130dSG.u = inputContent;
            c1055130dSG.LJIILIIL(inputContent.LIZIZ());
            inputContent.LIZJ = new InterfaceC1049920dJr() { // from class: X.0dT7
                @Override // X.InterfaceC1049920dJr
                public final void invoke(Object obj, Object obj2) {
                    boolean z;
                    if (Intrinsics.areEqual(obj, obj2)) {
                        return;
                    }
                    C1055130dSG c1055130dSG2 = c1055130dSG;
                    if (obj != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    c1055130dSG2.LJIILIIL(z);
                }
            };
        }
    }

    @Override // com.ss.android.ugc.aweme.comment.input.ICommentInputManager
    public final void t(Comment comment) {
        InterfaceC1054380dR3 interfaceC1054380dR3;
        Intrinsics.checkNotNullParameter(comment, "comment");
        C1055130dSG c1055130dSG = this.LIZIZ;
        if (c1055130dSG != null && (interfaceC1054380dR3 = c1055130dSG.E) != null) {
            interfaceC1054380dR3.t(comment);
        }
    }

    @Override // X.InterfaceC1049520dJD
    public final void vd(String str) {
        CommentRoot<?> commentRootLJIIJJI;
        String enterFrom = getEnterFrom();
        C1055130dSG c1055130dSG = this.LIZIZ;
        if (c1055130dSG != null) {
            commentRootLJIIJJI = c1055130dSG.LJIIJJI();
        } else {
            commentRootLJIIJJI = null;
        }
        C1054440dR9.LJIIL(getReplyComment(), commentRootLJIIJJI, str, enterFrom);
    }

    @Override // com.ss.android.ugc.aweme.comment.input.ICommentInputManager
    public final void LIZLLL(int i) {
        int i2;
        InputFunctionConfig inputFunctionConfig;
        C1055130dSG c1055130dSG = this.LIZIZ;
        if (c1055130dSG != null) {
            CommentInputParam commentInputParam = c1055130dSG.h;
            if (commentInputParam != null) {
                commentInputParam.LJIIJJI = i;
            }
            CommentInputParam commentInputParam2 = c1055130dSG.h;
            if (commentInputParam2 != null) {
                i2 = commentInputParam2.LJIIJJI;
            } else {
                i2 = 0;
            }
            c1055130dSG.p = c1055130dSG.LIZIZ(i2);
            CommentRoot<?> commentRootLJIIJJI = c1055130dSG.LJIIJJI();
            if ((commentRootLJIIJJI != null && C1052020dNF.LJIILL(commentRootLJIIJJI)) || (inputFunctionConfig = c1055130dSG.p) == null) {
                return;
            }
            inputFunctionConfig.setImageLivePhotoEnable(false);
        }
    }

    public CommentInputManager(CommentInputParam commentInputParam) {
        Intrinsics.checkNotNullParameter(commentInputParam, "commentInputParam");
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(commentInputParam, 265));
        CmtInputPresenterManager cmtInputPresenterManager = new CmtInputPresenterManager(commentInputParam, this);
        CommentInputParam commentInputParam2 = cmtInputPresenterManager.a;
        C1055130dSG c1055130dSG = new C1055130dSG(cmtInputPresenterManager, commentInputParam2.LIZ);
        c1055130dSG.h = commentInputParam2;
        c1055130dSG.l = cmtInputPresenterManager.b;
        c1055130dSG.f = C1041300d5x.LIZ(commentInputParam2.LIZ).dl1();
        Fragment fragment = commentInputParam2.LIZIZ;
        if (fragment != null) {
            c1055130dSG.e = fragment;
        }
        c1055130dSG.LIZ(commentInputParam2.LIZJ.LIZ());
        cmtInputPresenterManager.d = c1055130dSG;
        this.LIZIZ = c1055130dSG;
        this.LIZ = cmtInputPresenterManager;
        this.LIZJ = commentInputParam;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.comment.input.ICommentInputManager
    public final CommentInputManager LIZJ(InterfaceC1055830dTO service) {
        Object next;
        InterfaceC1055400dSh interfaceC1055400dSh;
        Intrinsics.checkNotNullParameter(service, "service");
        CmtInputPresenterManager cmtInputPresenterManager = this.LIZ;
        if (cmtInputPresenterManager != null) {
            if (Intrinsics.areEqual(service.getTag(), "commentInputManager_keyboard")) {
                C1055130dSG c1055130dSG = cmtInputPresenterManager.d;
                if (c1055130dSG != null && (interfaceC1055400dSh = c1055130dSG.C) != null) {
                    Intrinsics.checkNotNull(service, "null cannot be cast to non-null type com.ss.android.ugc.aweme.comment.services.OnKeyBoardService");
                    interfaceC1055400dSh.PL0((OnKeyBoardService) service);
                }
            } else {
                Iterator it = ((ArrayList) cmtInputPresenterManager.c).iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (Intrinsics.areEqual(service.getTag(), ((AbstractC1055280dSV) next).b)) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                AbstractC1055280dSV abstractC1055280dSV = (AbstractC1055280dSV) next;
                if (abstractC1055280dSV != null) {
                    abstractC1055280dSV.d = service;
                    return this;
                }
            }
        }
        return this;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0061  */
    @Override // com.ss.android.ugc.aweme.comment.input.ICommentInputManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(com.ss.android.ugc.aweme.comment.model.CameraCommentInputStruct r6) {
        /*
            r5 = this;
            r5.wd()
            X.0dSP r4 = new X.0dSP
            r4.<init>()
            X.0dSG r3 = r5.LIZIZ
            r2 = 0
            if (r3 == 0) goto L61
            boolean r1 = r3.f
            r0 = 1
            if (r1 != r0) goto L61
        L12:
            r4.LIZ = r0
            if (r3 == 0) goto L5f
            java.lang.Integer r0 = r3.LJFF()
            if (r0 == 0) goto L5f
            int r0 = r0.intValue()
        L20:
            r4.LIZIZ = r0
            r4.LJ = r2
            X.0dSG r0 = r5.LIZIZ
            r3 = 0
            if (r0 == 0) goto L5d
            com.ss.android.ugc.aweme.comment.ui.InputFunctionConfig r0 = r0.LJIIIIZZ()
        L2d:
            r4.LJIIIZ = r0
            X.0dSX r2 = r4.LIZ()
            X.0dSG r0 = r5.LIZIZ
            if (r0 == 0) goto L39
            X.0dSh r3 = r0.C
        L39:
            com.ss.android.ugc.aweme.comment.statistics.CommentMobParameters r1 = r2.LJIIIIZZ
            java.lang.String r0 = "showKeyboardByCameraFinish"
            LJIIZILJ(r3, r0, r1)
            X.0dSG r0 = r5.LIZIZ
            if (r0 == 0) goto L4b
            X.0dSh r0 = r0.C
            if (r0 == 0) goto L4b
            r0.bI(r2)
        L4b:
            com.ss.android.ugc.aweme.comment.input.InputContent r0 = r5.Na()
            if (r0 == 0) goto L5c
            com.ss.android.ugc.aweme.comment.model.CameraCommentInputStruct r1 = r0.LJIIIIZZ
            r0.LJIIIIZZ = r6
            X.0dJr r0 = r0.LIZJ
            if (r0 == 0) goto L5c
            r0.invoke(r1, r6)
        L5c:
            return
        L5d:
            r0 = r3
            goto L2d
        L5f:
            r0 = 0
            goto L20
        L61:
            r0 = 0
            goto L12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.commentinputmanager.CommentInputManager.LJFF(com.ss.android.ugc.aweme.comment.model.CameraCommentInputStruct):void");
    }

    @Override // com.ss.android.ugc.aweme.comment.input.ICommentInputManager
    public final CommentInputManager LJIIJJI(String tag) {
        Object next;
        CmtInputPresenterManager cmtInputPresenterManager = this.LIZ;
        if (cmtInputPresenterManager != null) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            Iterator it = ((ArrayList) cmtInputPresenterManager.c).iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(((AbstractC1055280dSV) next).b, tag)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            AbstractC1055280dSV abstractC1055280dSV = (AbstractC1055280dSV) next;
            if (abstractC1055280dSV != null) {
                if (abstractC1055280dSV.e.LIZ(abstractC1055280dSV.b) != null) {
                    C1055440dSl viewFinder = abstractC1055280dSV.e;
                    Intrinsics.checkNotNullParameter(viewFinder, "viewFinder");
                    abstractC1055280dSV.getClass();
                    abstractC1055280dSV.LIZLLL(viewFinder);
                }
                abstractC1055280dSV.LIZJ();
            }
        }
        return this;
    }

    @Override // X.InterfaceC1049520dJD
    public final void Ld(String str) {
        if (this.LIZIZ == null || TextUtils.isEmpty(str)) {
            return;
        }
        if (Na() == null) {
            qd(new InputContent());
        }
        try {
            Intrinsics.checkNotNull(str);
            JSONObject jSONObject = new JSONObject(str);
            InputContent inputContentNa = Na();
            Intrinsics.checkNotNull(inputContentNa);
            CommentGroupChatModel commentGroupChatModel = new CommentGroupChatModel();
            commentGroupChatModel.setConversationId(jSONObject.optString("id"));
            commentGroupChatModel.setConversationShortId(Long.valueOf(jSONObject.optLong("shortId")));
            commentGroupChatModel.setGroupName(jSONObject.optString("name"));
            InputContent.LJI(inputContentNa, null, null, null, null, null, commentGroupChatModel, 95);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com4.com66.com309", "ingrcha3riccon2", "java/lang/Throwable", ProfileManager.VERSION);
            InputContent inputContentNa2 = Na();
            Intrinsics.checkNotNull(inputContentNa2);
            inputContentNa2.LIZ();
        }
    }

    @Override // X.InterfaceC1049520dJD
    public final void Oa(boolean z) {
        InterfaceC1055620dT3 interfaceC1055620dT3;
        InputContent inputContent;
        FragmentActivity fragmentActivity;
        C1055130dSG c1055130dSG;
        InterfaceC1054380dR3 interfaceC1054380dR3;
        if (((Boolean) CommentFixCameraReplySettings.LIZ.getValue()).booleanValue()) {
            Context context = getContext();
            if (context instanceof FragmentActivity) {
                fragmentActivity = (FragmentActivity) context;
            } else {
                fragmentActivity = null;
            }
            C1045850dDI c1045850dDILIZIZ = C1042830d8Q.LIZIZ(fragmentActivity);
            if ((c1045850dDILIZIZ == null || !c1045850dDILIZIZ.f) && (c1055130dSG = this.LIZIZ) != null && (interfaceC1054380dR3 = c1055130dSG.E) != null) {
                interfaceC1054380dR3.ah0(null);
            }
        }
        C1055130dSG c1055130dSG2 = this.LIZIZ;
        if (c1055130dSG2 != null && (inputContent = c1055130dSG2.u) != null && inputContent.LIZIZ()) {
            CommentInputManagerExtKt.LJI(null, false, false, "click_camera", this, new ALambdaS137S0110000_24(this, z, 1));
            return;
        }
        C1055130dSG c1055130dSG3 = this.LIZIZ;
        if (c1055130dSG3 == null || (interfaceC1055620dT3 = c1055130dSG3.F) == null) {
            return;
        }
        interfaceC1055620dT3.YQ0(z);
    }

    @Override // X.InterfaceC1049520dJD
    public final void Fd(VideoCommentPageParam videoCommentPageParam) {
        CommentInputParam commentInputParam;
        InterfaceC1052840dOZ commentHostAwemePlayerDelegate;
        C1054510dRG c1054510dRGLJIIIZ;
        CommentPublishScene commentPublishScene;
        String strValueOf;
        CommentInputParam commentInputParam2;
        CommentListScene commentListScene;
        C1054510dRG c1054510dRGLJIIIZ2;
        String previousPage;
        C1054510dRG c1054510dRGLJIIIZ3;
        String enterFrom;
        C1055130dSG c1055130dSG = this.LIZIZ;
        String str = null;
        if (c1055130dSG != null && (c1054510dRGLJIIIZ3 = c1055130dSG.LJIIIZ()) != null) {
            if (videoCommentPageParam != null) {
                enterFrom = videoCommentPageParam.getEnterFrom();
            } else {
                enterFrom = null;
            }
            c1054510dRGLJIIIZ3.LIZ = enterFrom;
        }
        C1055130dSG c1055130dSG2 = this.LIZIZ;
        if (c1055130dSG2 != null && (c1054510dRGLJIIIZ2 = c1055130dSG2.LJIIIZ()) != null) {
            if (videoCommentPageParam != null) {
                previousPage = videoCommentPageParam.getPreviousPage();
            } else {
                previousPage = null;
            }
            c1054510dRGLJIIIZ2.LIZIZ = previousPage;
        }
        C1055130dSG c1055130dSG3 = this.LIZIZ;
        if (c1055130dSG3 != null && (c1054510dRGLJIIIZ = c1055130dSG3.LJIIIZ()) != null) {
            if (videoCommentPageParam == null || (commentListScene = videoCommentPageParam.getCommentListScene()) == null || (strValueOf = commentListScene.toString()) == null) {
                C1055130dSG c1055130dSG4 = this.LIZIZ;
                if (c1055130dSG4 != null && (commentInputParam2 = c1055130dSG4.h) != null) {
                    commentPublishScene = commentInputParam2.LIZLLL;
                } else {
                    commentPublishScene = null;
                }
                strValueOf = String.valueOf(commentPublishScene);
            }
            c1054510dRGLJIIIZ.LIZJ = strValueOf;
        }
        C1055130dSG c1055130dSG5 = this.LIZIZ;
        if (c1055130dSG5 != null) {
            if (videoCommentPageParam != null) {
                commentHostAwemePlayerDelegate = videoCommentPageParam.getCommentHostAwemePlayerDelegate();
            } else {
                commentHostAwemePlayerDelegate = null;
            }
            c1055130dSG5.LIZ(commentHostAwemePlayerDelegate);
        }
        if (((Boolean) CommentTimeSpanFixSetting.LIZ.getValue()).booleanValue() && (commentInputParam = this.LIZJ) != null) {
            boolean z = false;
            if (videoCommentPageParam != null && videoCommentPageParam.getCanShowTimeComment()) {
                z = true;
            }
            commentInputParam.LJIIL = z;
        }
        if (videoCommentPageParam != null) {
            C1055130dSG c1055130dSG6 = this.LIZIZ;
            if (c1055130dSG6 != null) {
                c1055130dSG6.I = videoCommentPageParam.showReplyWithInsertCid();
            }
            C1055130dSG c1055130dSG7 = this.LIZIZ;
            if (c1055130dSG7 != null) {
                Object obj = videoCommentPageParam.getExtra().get("account_type");
                if (obj instanceof String) {
                    str = (String) obj;
                }
                c1055130dSG7.f2861J = str;
            }
        }
    }

    @Override // X.InterfaceC1049520dJD
    public final void Gd(CharSequence charSequence) {
        String strLJII;
        String cid;
        C1054330dQy c1054330dQy = (C1054330dQy) this.LIZLLL.getValue();
        C1055130dSG c1055130dSG = this.LIZIZ;
        if (c1055130dSG != null) {
            strLJII = c1055130dSG.LJII();
        } else {
            strLJII = null;
        }
        Comment replyComment = getReplyComment();
        if (replyComment != null) {
            cid = replyComment.getCid();
        } else {
            cid = null;
        }
        String strValueOf = String.valueOf(charSequence);
        c1054330dQy.getClass();
        if (strLJII != null && strLJII.length() != 0) {
            String strLIZ = C1054330dQy.LIZ(strLJII, cid);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setEditContentModified(before): ");
            sb.append(strLIZ);
            sb.append(", ");
            sb.append(true);
            sb.append(", ");
            sb.append(strValueOf);
            Log.i("ffxxxx", StringBuilderCache.release(sb));
            C1054350dR0 c1054350dR0 = (C1054350dR0) ((LinkedHashMap) c1054330dQy.LIZ).get(strLIZ);
            if (c1054350dR0 == null) {
                c1054330dQy.LIZ.put(strLIZ, new C1054350dR0(false, null, strValueOf));
            } else if (c1054350dR0.LIZ) {
                Boolean bool = c1054350dR0.LIZIZ;
                if (bool == null) {
                    c1054350dR0.LIZIZ = Boolean.FALSE;
                    c1054350dR0.LIZJ = strValueOf;
                } else {
                    Boolean bool2 = Boolean.TRUE;
                    if (!Intrinsics.areEqual(bool, bool2) && (!strValueOf.equals(c1054350dR0.LIZJ))) {
                        c1054350dR0.LIZIZ = bool2;
                    }
                }
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("setEditContentModified(after): ");
            sb2.append(((LinkedHashMap) c1054330dQy.LIZ).get(strLIZ));
            Log.i("ffxxxx", StringBuilderCache.release(sb2));
        }
    }

    @Override // com.ss.android.ugc.aweme.comment.input.ICommentInputManager
    public final CommentInputManager LJIIJ(View view, String str) {
        CmtInputPresenterManager cmtInputPresenterManager = this.LIZ;
        if (cmtInputPresenterManager != null) {
            cmtInputPresenterManager.LIZ(view, str);
        }
        return this;
    }

    @Override // com.ss.android.ugc.aweme.comment.input.ICommentInputManager
    public final void LJI(View.OnClickListener onClickListener, AvatarImageView view) {
        Intrinsics.checkNotNullParameter(view, "view");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS33S0200000_20(onClickListener, this, 33));
    }

    @Override // com.ss.android.ugc.aweme.comment.input.ICommentInputManager
    public final void LJIIIZ(User user, CommentMobParameters commentMobParameters) {
        LJIJJ(user, commentMobParameters, new C1055220dSP());
    }

    @Override // com.ss.android.ugc.aweme.comment.input.ICommentInputManager
    public final KeyboardFragment LJIIIIZZ(CommentColorMode commentColorMode, boolean z) {
        boolean z2;
        CharSequence charSequenceKc0;
        InputFunctionConfig inputFunctionConfigLJIIIIZZ;
        InterfaceC1055400dSh interfaceC1055400dSh;
        InterfaceC1055400dSh interfaceC1055400dSh2;
        InterfaceC1055630dT4 interfaceC1055630dT4;
        Integer numLJFF;
        C1055220dSP c1055220dSP = new C1055220dSP();
        C1055130dSG c1055130dSG = this.LIZIZ;
        int iIntValue = 0;
        if (c1055130dSG != null && c1055130dSG.f) {
            z2 = true;
        } else {
            z2 = false;
        }
        c1055220dSP.LIZ = z2;
        if (c1055130dSG != null && (numLJFF = c1055130dSG.LJFF()) != null) {
            iIntValue = numLJFF.intValue();
        }
        c1055220dSP.LIZIZ = iIntValue;
        C1055130dSG c1055130dSG2 = this.LIZIZ;
        if (c1055130dSG2 != null && (interfaceC1055630dT4 = c1055130dSG2.A) != null) {
            charSequenceKc0 = interfaceC1055630dT4.Kc0(true);
        } else {
            charSequenceKc0 = null;
        }
        c1055220dSP.LIZJ = charSequenceKc0;
        C1055130dSG c1055130dSG3 = this.LIZIZ;
        if (c1055130dSG3 != null) {
            inputFunctionConfigLJIIIIZZ = c1055130dSG3.LJIIIIZZ();
        } else {
            inputFunctionConfigLJIIIIZZ = null;
        }
        c1055220dSP.LJIIIZ = inputFunctionConfigLJIIIIZZ;
        if (commentColorMode == null) {
            commentColorMode = CommentColorMode.MODE_LIGHT;
        }
        c1055220dSP.LIZIZ(commentColorMode);
        c1055220dSP.LJIILLIIL = z;
        C1055130dSG c1055130dSG4 = this.LIZIZ;
        if (c1055130dSG4 != null) {
            interfaceC1055400dSh = c1055130dSG4.C;
        } else {
            interfaceC1055400dSh = null;
        }
        LJIIZILJ(interfaceC1055400dSh, "showKeyboard", null);
        C1055130dSG c1055130dSG5 = this.LIZIZ;
        if (c1055130dSG5 == null || (interfaceC1055400dSh2 = c1055130dSG5.C) == null) {
            return null;
        }
        return interfaceC1055400dSh2.cU0(c1055220dSP.LIZ());
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0066  */
    @Override // com.ss.android.ugc.aweme.comment.input.ICommentInputManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIL(com.ss.android.ugc.aweme.profile.model.User r6, com.ss.android.ugc.aweme.comment.statistics.CommentMobParameters r7) {
        /*
            r5 = this;
            java.lang.String r0 = "replyUser"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "commentMobParameters"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            X.0dSP r4 = new X.0dSP
            r4.<init>()
            X.0dSG r3 = r5.LIZIZ
            r2 = 0
            if (r3 == 0) goto L66
            boolean r1 = r3.f
            r0 = 1
            if (r1 != r0) goto L66
        L19:
            r4.LIZ = r0
            if (r3 == 0) goto L64
            java.lang.Integer r0 = r3.LJFF()
            if (r0 == 0) goto L64
            int r0 = r0.intValue()
        L27:
            r4.LIZIZ = r0
            r4.LIZLLL = r6
            r4.LJI = r2
            r4.LJIIIIZZ = r7
            X.0dSG r0 = r5.LIZIZ
            r2 = 0
            if (r0 == 0) goto L62
            com.ss.android.ugc.aweme.comment.ui.InputFunctionConfig r0 = r0.LJIIIIZZ()
        L38:
            r4.LJIIIZ = r0
            boolean r0 = X.C1055500dSr.LIZIZ()
            if (r0 == 0) goto L47
            com.ss.android.ugc.aweme.comment.constants.CommentColorMode r0 = X.C1041280d5v.LIZJ()
            r4.LIZIZ(r0)
        L47:
            X.0dSX r1 = r4.LIZ()
            X.0dSG r0 = r5.LIZIZ
            if (r0 == 0) goto L51
            X.0dSh r2 = r0.C
        L51:
            java.lang.String r0 = "showKeyboardByFastComment"
            LJIIZILJ(r2, r0, r7)
            X.0dSG r0 = r5.LIZIZ
            if (r0 == 0) goto L61
            X.0dSh r0 = r0.C
            if (r0 == 0) goto L61
            r0.bI(r1)
        L61:
            return
        L62:
            r0 = r2
            goto L38
        L64:
            r0 = 0
            goto L27
        L66:
            r0 = 0
            goto L19
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.commentinputmanager.CommentInputManager.LJIIL(com.ss.android.ugc.aweme.profile.model.User, com.ss.android.ugc.aweme.comment.statistics.CommentMobParameters):void");
    }

    @Override // X.InterfaceC1049520dJD
    public final void Bd(C1055300dSX param, InputContent inputContent) {
        boolean z;
        CharSequence charSequenceKc0;
        InputFunctionConfig inputFunctionConfigLJIIIIZZ;
        InterfaceC1055400dSh interfaceC1055400dSh;
        C1055130dSG c1055130dSG;
        InterfaceC1055610dT2 interfaceC1055610dT2LJI;
        String strLJII;
        String cid;
        InterfaceC1054380dR3 interfaceC1054380dR3;
        Comment replyComment;
        InterfaceC1055630dT4 interfaceC1055630dT4;
        Integer numLJFF;
        Intrinsics.checkNotNullParameter(param, "param");
        C1055130dSG c1055130dSG2 = this.LIZIZ;
        int iIntValue = 0;
        if (c1055130dSG2 != null && c1055130dSG2.f) {
            z = true;
        } else {
            z = false;
        }
        param.LIZIZ = z;
        if (c1055130dSG2 != null && (numLJFF = c1055130dSG2.LJFF()) != null) {
            iIntValue = numLJFF.intValue();
        }
        param.LIZLLL = iIntValue;
        C1055130dSG c1055130dSG3 = this.LIZIZ;
        InterfaceC1055400dSh interfaceC1055400dSh2 = null;
        if (c1055130dSG3 != null && (interfaceC1055630dT4 = c1055130dSG3.A) != null) {
            charSequenceKc0 = interfaceC1055630dT4.Kc0(true);
        } else {
            charSequenceKc0 = null;
        }
        param.LIZJ = charSequenceKc0;
        C1055130dSG c1055130dSG4 = this.LIZIZ;
        if (c1055130dSG4 != null) {
            inputFunctionConfigLJIIIIZZ = c1055130dSG4.LJIIIIZZ();
        } else {
            inputFunctionConfigLJIIIIZZ = null;
        }
        param.LJIIIZ = inputFunctionConfigLJIIIIZZ;
        if (inputContent != null && (c1055130dSG = this.LIZIZ) != null && (interfaceC1055610dT2LJI = c1055130dSG.LJI()) != null) {
            C1055130dSG c1055130dSG5 = this.LIZIZ;
            if (c1055130dSG5 != null) {
                strLJII = c1055130dSG5.LJII();
            } else {
                strLJII = null;
            }
            C1055130dSG c1055130dSG6 = this.LIZIZ;
            if (c1055130dSG6 != null && (interfaceC1054380dR3 = c1055130dSG6.E) != null && (replyComment = interfaceC1054380dR3.getReplyComment()) != null) {
                cid = replyComment.getCid();
            } else {
                cid = null;
            }
            ((C1055180dSL) interfaceC1055610dT2LJI).DR0(inputContent, strLJII, cid);
        }
        C1055130dSG c1055130dSG7 = this.LIZIZ;
        if (c1055130dSG7 != null) {
            interfaceC1055400dSh2 = c1055130dSG7.C;
        }
        LJIIZILJ(interfaceC1055400dSh2, "showKeyboardCommon", param.LJIIIIZZ);
        C1055130dSG c1055130dSG8 = this.LIZIZ;
        if (c1055130dSG8 != null && (interfaceC1055400dSh = c1055130dSG8.C) != null) {
            interfaceC1055400dSh.bI(param);
        }
    }

    public static void LJIIZILJ(InterfaceC1055400dSh interfaceC1055400dSh, String str, CommentMobParameters commentMobParameters) {
        String groupId;
        if (interfaceC1055400dSh == null) {
            C1052540dO5 c1052540dO5 = new C1052540dO5(Business.PUBLISH, "showKeyBoardAbility_null", "CommentInputManager", str);
            Pair[] pairArr = new Pair[2];
            String enterFrom = null;
            if (commentMobParameters != null) {
                groupId = commentMobParameters.getGroupId();
            } else {
                groupId = null;
            }
            pairArr[0] = TuplesKt.to("group_id", groupId);
            if (commentMobParameters != null) {
                enterFrom = commentMobParameters.getEnterFrom();
            }
            pairArr[1] = TuplesKt.to("enter_from", enterFrom);
            C1052590dOA.LIZ(c1052540dO5, true, MapsKt__MapsKt.mutableMapOf(pairArr));
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(": ability == null");
            C1053000dOp.LJFF(StringBuilderCache.release(sb));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x007c  */
    @Override // X.InterfaceC1049520dJD
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void ud(java.lang.CharSequence r6, boolean r7, com.ss.android.ugc.aweme.comment.statistics.CommentMobParameters r8) {
        /*
            r5 = this;
            X.0dSP r2 = new X.0dSP
            r2.<init>()
            X.0dSG r4 = r5.LIZIZ
            r3 = 0
            if (r4 == 0) goto L7c
            boolean r1 = r4.f
            r0 = 1
            if (r1 != r0) goto L7c
        Lf:
            r2.LIZ = r0
            if (r4 == 0) goto L1d
            java.lang.Integer r0 = r4.LJFF()
            if (r0 == 0) goto L1d
            int r3 = r0.intValue()
        L1d:
            r2.LIZIZ = r3
            r2.LJ = r7
            boolean r0 = android.text.TextUtils.isEmpty(r6)
            r1 = 0
            if (r0 == 0) goto L34
            X.0dSG r0 = r5.LIZIZ
            if (r0 == 0) goto L7a
            X.0dT4 r0 = r0.A
            if (r0 == 0) goto L7a
            java.lang.CharSequence r6 = r0.CS()
        L34:
            r2.LIZJ = r6
            X.0dSG r0 = r5.LIZIZ
            if (r0 == 0) goto L78
            com.ss.android.ugc.aweme.comment.ui.InputFunctionConfig r0 = r0.LJIIIIZZ()
        L3e:
            r2.LJIIIZ = r0
            if (r8 == 0) goto L44
            r2.LJIIIIZZ = r8
        L44:
            X.0dSG r0 = r5.LIZIZ
            if (r0 == 0) goto L76
            androidx.fragment.app.FragmentActivity r0 = r0.b
        L4a:
            com.ss.android.ugc.aweme.comment.viewmodel.CommentColorViewModel r0 = X.C1041280d5v.LIZIZ(r0)
            if (r0 == 0) goto L56
            com.ss.android.ugc.aweme.comment.constants.CommentColorMode r0 = r0.Yk1()
            if (r0 != 0) goto L58
        L56:
            com.ss.android.ugc.aweme.comment.constants.CommentColorMode r0 = com.ss.android.ugc.aweme.comment.constants.CommentColorMode.MODE_LIGHT
        L58:
            r2.LIZIZ(r0)
            X.0dSG r0 = r5.LIZIZ
            if (r0 == 0) goto L61
            X.0dSh r1 = r0.C
        L61:
            java.lang.String r0 = "showKeyboard"
            LJIIZILJ(r1, r0, r8)
            X.0dSG r0 = r5.LIZIZ
            if (r0 == 0) goto L75
            X.0dSh r1 = r0.C
            if (r1 == 0) goto L75
            X.0dSX r0 = r2.LIZ()
            r1.bI(r0)
        L75:
            return
        L76:
            r0 = r1
            goto L4a
        L78:
            r0 = r1
            goto L3e
        L7a:
            r6 = r1
            goto L34
        L7c:
            r0 = 0
            goto Lf
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.commentinputmanager.CommentInputManager.ud(java.lang.CharSequence, boolean, com.ss.android.ugc.aweme.comment.statistics.CommentMobParameters):void");
    }

    public final void LJIJJ(User user, CommentMobParameters commentMobParameters, C1055220dSP c1055220dSP) {
        boolean z;
        int iIntValue;
        InputFunctionConfig inputFunctionConfigLJIIIIZZ;
        Boolean boolValueOf;
        Boolean boolValueOf2;
        InterfaceC1055400dSh interfaceC1055400dSh;
        InterfaceC1055710dTC interfaceC1055710dTC;
        FragmentActivity fragmentActivity;
        CommentColorMode commentColorModeYk1;
        Integer numLJFF;
        C1055130dSG c1055130dSG = this.LIZIZ;
        if (c1055130dSG != null && c1055130dSG.f) {
            z = true;
        } else {
            z = false;
        }
        c1055220dSP.LIZ = z;
        if (c1055130dSG != null && (numLJFF = c1055130dSG.LJFF()) != null) {
            iIntValue = numLJFF.intValue();
        } else {
            iIntValue = 0;
        }
        c1055220dSP.LIZIZ = iIntValue;
        c1055220dSP.LIZLLL = user;
        c1055220dSP.LJIIIIZZ = commentMobParameters;
        C1055130dSG c1055130dSG2 = this.LIZIZ;
        InterfaceC1055400dSh interfaceC1055400dSh2 = null;
        if (c1055130dSG2 != null) {
            inputFunctionConfigLJIIIIZZ = c1055130dSG2.LJIIIIZZ();
        } else {
            inputFunctionConfigLJIIIIZZ = null;
        }
        c1055220dSP.LJIIIZ = inputFunctionConfigLJIIIIZZ;
        C1055130dSG c1055130dSG3 = this.LIZIZ;
        if (c1055130dSG3 != null && !c1055130dSG3.f && (fragmentActivity = c1055130dSG3.b) != null) {
            CommentColorViewModel commentColorViewModelLIZIZ = C1041280d5v.LIZIZ(fragmentActivity);
            if (commentColorViewModelLIZIZ == null || (commentColorModeYk1 = commentColorViewModelLIZIZ.Yk1()) == null) {
                commentColorModeYk1 = CommentColorMode.MODE_LIGHT;
            }
            c1055220dSP.LIZIZ(commentColorModeYk1);
        }
        C1055300dSX c1055300dSXLIZ = c1055220dSP.LIZ();
        C1055130dSG c1055130dSG4 = this.LIZIZ;
        if (c1055130dSG4 != null && (interfaceC1055710dTC = c1055130dSG4.z) != null) {
            boolValueOf = Boolean.valueOf(interfaceC1055710dTC.ad1());
        } else {
            boolValueOf = null;
        }
        c1055300dSXLIZ.LJIILIIL = boolValueOf;
        C1055130dSG c1055130dSG5 = this.LIZIZ;
        if (c1055130dSG5 != null) {
            boolValueOf2 = Boolean.valueOf(C1055430dSk.LIZ(c1055130dSG5));
        } else {
            boolValueOf2 = null;
        }
        c1055300dSXLIZ.LJIILJJIL = boolValueOf2;
        C1055130dSG c1055130dSG6 = this.LIZIZ;
        if (c1055130dSG6 != null) {
            interfaceC1055400dSh2 = c1055130dSG6.C;
        }
        LJIIZILJ(interfaceC1055400dSh2, "showKeyboardReplyUser", commentMobParameters);
        C1055130dSG c1055130dSG7 = this.LIZIZ;
        if (c1055130dSG7 != null && (interfaceC1055400dSh = c1055130dSG7.C) != null) {
            interfaceC1055400dSh.bI(c1055300dSXLIZ);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x0098  */
    @Override // com.ss.android.ugc.aweme.comment.input.ICommentInputManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJII(java.lang.String r8, com.ss.android.ugc.aweme.comment.statistics.CommentMobParameters r9, X.C1046840dEt r10) {
        /*
            Method dump skipped, instructions count: 271
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.commentinputmanager.CommentInputManager.LJII(java.lang.String, com.ss.android.ugc.aweme.comment.statistics.CommentMobParameters, X.0dEt):void");
    }

    @Override // X.InterfaceC1049520dJD
    public final void Md(int i, List list, boolean z) {
        CommentRoot<?> commentRootLJIIJJI;
        String eventType;
        String str;
        User userLIZIZ;
        int length;
        String strSubstring;
        int length2;
        String strSubstring2;
        C1055130dSG c1055130dSG = this.LIZIZ;
        String uid = null;
        if (c1055130dSG != null) {
            commentRootLJIIJJI = c1055130dSG.LJIIJJI();
        } else {
            commentRootLJIIJJI = null;
        }
        C1055130dSG c1055130dSG2 = this.LIZIZ;
        if (c1055130dSG2 != null) {
            eventType = c1055130dSG2.getEventType();
        } else {
            eventType = null;
        }
        if (list != null) {
            IHomepageService iHomepageServiceLJII = HomepageCommonService.LJII();
            Intrinsics.checkNotNullExpressionValue(iHomepageServiceLJII, "getService(...)");
            IEmojiService iEmojiServiceLJJJJI = EmojiServiceImpl.LJJJJI();
            Intrinsics.checkNotNullExpressionValue(iEmojiServiceLJJJJI, "getService(...)");
            StringBuilder sb = new StringBuilder();
            HashBiMap<String, String> hashBiMapLJJJIL = iEmojiServiceLJJJJI.LJJJIL();
            try {
                if (hashBiMapLJJJIL.size() == 0) {
                    String str2 = (String) list.get(0);
                    if (str2 != null) {
                        length = str2.length();
                    } else {
                        length = 0;
                    }
                    String str3 = (String) list.get(0);
                    if (str3 == null) {
                        strSubstring = null;
                    } else {
                        strSubstring = str3.substring(1, length - 1);
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    }
                    sb.append(strSubstring);
                    int size = list.size();
                    for (int i2 = 1; i2 < size; i2++) {
                        String str4 = (String) list.get(i2);
                        if (str4 != null && (length2 = str4.length()) >= 3) {
                            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                            String str5 = (String) list.get(i2);
                            if (str5 != null) {
                                strSubstring2 = str5.substring(1, length2 - 1);
                                Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                            } else {
                                strSubstring2 = null;
                            }
                            sb.append(strSubstring2);
                        }
                    }
                } else {
                    sb.append(hashBiMapLJJJIL.inverse().get(list.get(0)));
                    int size2 = list.size();
                    for (int i3 = 1; i3 < size2; i3++) {
                        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                        sb.append(hashBiMapLJJJIL.inverse().get(list.get(i3)));
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.sta1.emo18", "lailems", "java/lang/Exception", ProfileManager.VERSION);
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", eventType);
            eventMapBuilderNewBuilder.appendParam("emoji_selected_from", "outer_rec");
            eventMapBuilderNewBuilder.appendParam("emoji_name_list", sb.toString());
            if (commentRootLJIIJJI != null) {
                str = commentRootLJIIJJI.LIZ;
            } else {
                str = null;
            }
            eventMapBuilderNewBuilder.appendParam("group_id", str);
            if (commentRootLJIIJJI != null && (userLIZIZ = commentRootLJIIJJI.LIZIZ()) != null) {
                uid = userLIZIZ.getUid();
            }
            eventMapBuilderNewBuilder.appendParam("author_id", uid);
            eventMapBuilderNewBuilder.appendParam("impr_id", iHomepageServiceLJII.LJJIJLIJ());
            eventMapBuilderNewBuilder.appendParam("default", !z ? 1 : 0);
            eventMapBuilderNewBuilder.appendParam("content_type", "emoji");
            eventMapBuilderNewBuilder.appendParam("is_reorganized", i);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("emoji_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.statistics.EmojiStatistics", "com.ss.android.ugc.aweme.comment.statistics.EmojiStatistics", "logAilabEmojiShow", "(Lcom/ss/android/ugc/aweme/comment/root/CommentRoot;Ljava/util/List;ZLjava/lang/String;ZI)V", "0");
        }
    }

    @Override // com.ss.android.ugc.aweme.comment.input.ICommentInputManager
    public final void X9(String commentStr, String str, String str2, String str3) {
        InterfaceC1054380dR3 interfaceC1054380dR3;
        Intrinsics.checkNotNullParameter(commentStr, "commentStr");
        C1055130dSG c1055130dSG = this.LIZIZ;
        if (c1055130dSG != null && (interfaceC1054380dR3 = c1055130dSG.E) != null) {
            interfaceC1054380dR3.X9(commentStr, str, str2, str3);
        }
    }

    @Override // X.InterfaceC1049520dJD
    public final void nd(int i, int i2, String str, boolean z) {
        CommentRoot<?> commentRootLJIIJJI;
        String eventType;
        String str2;
        User userLIZIZ;
        C1055130dSG c1055130dSG = this.LIZIZ;
        String uid = null;
        if (c1055130dSG != null) {
            commentRootLJIIJJI = c1055130dSG.LJIIJJI();
        } else {
            commentRootLJIIJJI = null;
        }
        C1055130dSG c1055130dSG2 = this.LIZIZ;
        if (c1055130dSG2 != null) {
            eventType = c1055130dSG2.getEventType();
        } else {
            eventType = null;
        }
        C1055130dSG c1055130dSG3 = this.LIZIZ;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", eventType);
        eventMapBuilderNewBuilder.appendParam("emoji_selected_from", "outer_rec");
        eventMapBuilderNewBuilder.appendParam("impr_position", i + 1);
        eventMapBuilderNewBuilder.appendParam("emoji_name", str);
        if (commentRootLJIIJJI != null) {
            str2 = commentRootLJIIJJI.LIZ;
        } else {
            str2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", str2);
        if (commentRootLJIIJJI != null && (userLIZIZ = commentRootLJIIJJI.LIZIZ()) != null) {
            uid = userLIZIZ.getUid();
        }
        eventMapBuilderNewBuilder.appendParam("author_id", uid);
        eventMapBuilderNewBuilder.appendParam("impr_id", HomepageCommonService.LJII().LJJIJLIJ());
        eventMapBuilderNewBuilder.appendParam("default", !z ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("is_reorganized", i2);
        eventMapBuilderNewBuilder.appendParam("content_type", "emoji");
        C1053220dPB.LIZ(eventMapBuilderNewBuilder, c1055130dSG3, SupportedCmtTrackChainEvents.EMOJI_CLICK);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("emoji_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.statistics.EmojiStatistics", "com.ss.android.ugc.aweme.comment.statistics.EmojiStatistics", "logAilabEmojiClick", "(Lcom/ss/android/ugc/aweme/comment/root/CommentRoot;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;ZILcom/ss/android/ugc/aweme/comment/statistics/ICommentTrackNode;)V", "0");
    }
}
