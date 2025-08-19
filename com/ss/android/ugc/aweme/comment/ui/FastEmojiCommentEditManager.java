package com.ss.android.ugc.aweme.comment.ui;

import X.C1052020dNF;
import X.C1052650dOG;
import X.C1055930dTY;
import X.C1060940dbd;
import X.C963380b4H;
import X.InterfaceC1049520dJD;
import X.InterfaceC1060950dbe;
import Y.AConsumerS111S0100000_24;
import Y.AOSubscribeS772S0100000_24;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentEmoji;
import com.ss.android.ugc.aweme.comment.param.PublishMobParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.detail.ui.FadeImageView;
import com.ss.android.ugc.aweme.emoji.interfaces.ISmallEmojiAdapter;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS382S0000000_24;
import kotlin.jvm.internal.ALambdaS1010S0100000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;

/* loaded from: classes18.dex */
public final class FastEmojiCommentEditManager extends NormalCommentEditManager {
    public final List<C1060940dbd> LJIILIIL;

    @Override // com.ss.android.ugc.aweme.comment.ui.NormalCommentEditManager, X.InterfaceC1048630dHm
    public final void v1(boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.comment.ui.NormalCommentEditManager, X.InterfaceC1048630dHm
    public final void o3() {
        LJIIIIZZ();
        LJII();
    }

    public final void LJIIIIZZ() {
        FadeImageView fadeImageView = this.LIZIZ;
        if (fadeImageView != null) {
            fadeImageView.setVisibility(8);
        }
        FadeImageView fadeImageView2 = this.LIZJ;
        if (fadeImageView2 != null) {
            fadeImageView2.setVisibility(8);
        }
        FadeImageView fadeImageView3 = this.LIZLLL;
        if (fadeImageView3 != null) {
            fadeImageView3.setVisibility(8);
        }
        FadeImageView fadeImageView4 = this.LJ;
        if (fadeImageView4 != null) {
            fadeImageView4.setVisibility(8);
        }
    }

    public final void LJII() {
        Observable.create(new AOSubscribeS772S0100000_24(this, 2)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS111S0100000_24(new ALambdaS908S0100000_24(this, 248), 15), new AConsumerS111S0100000_24(AFLambdaS382S0000000_24.get$arr$(50), 15));
    }

    public final List<CommentEmoji> LJFF() {
        Context context;
        ArrayList arrayList = new ArrayList();
        List<String> listTake = CollectionsKt___CollectionsKt.take(C1055930dTY.LIZ().LIZ(null).LIZ, 3);
        ALog.i("FastEmojiPresenter", listTake.toString());
        for (String str : listTake) {
            ISmallEmojiAdapter smartAdapter = EmojiServiceProxy.get().getSmartAdapter();
            InterfaceC1049520dJD interfaceC1049520dJD = this.LJIIJJI;
            if (interfaceC1049520dJD != null) {
                context = interfaceC1049520dJD.getContext();
            } else {
                context = null;
            }
            Drawable realDrawable = smartAdapter.getRealDrawable(context, str);
            if (realDrawable != null) {
                CommentEmoji commentEmoji = new CommentEmoji();
                commentEmoji.LJI(realDrawable);
                commentEmoji.LJII(str);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append(str);
                sb.append(str);
                commentEmoji.LJFF(StringBuilderCache.release(sb));
                arrayList.add(commentEmoji);
            }
        }
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.comment.ui.NormalCommentEditManager
    public final void LIZJ(CommentRoot<?> commentRoot) {
        super.LIZJ(commentRoot);
        LJIIIIZZ();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FastEmojiCommentEditManager(C1052650dOG dependency) {
        super(dependency);
        Intrinsics.checkNotNullParameter(dependency, "dependency");
        this.LJIILIIL = new CopyOnWriteArrayList();
    }

    @Override // com.ss.android.ugc.aweme.comment.ui.NormalCommentEditManager, X.InterfaceC1048630dHm
    public final void m3(Comment comment) {
        String awemeId;
        String strLIZIZ;
        String text;
        Iterator it = ((CopyOnWriteArrayList) this.LJIILIIL).iterator();
        while (it.hasNext()) {
            C1060940dbd c1060940dbd = (C1060940dbd) it.next();
            String str = c1060940dbd.LIZ;
            String awemeId2 = null;
            if (comment != null) {
                awemeId = comment.getAwemeId();
            } else {
                awemeId = null;
            }
            if (Intrinsics.areEqual(str, awemeId)) {
                CommentEmoji commentEmoji = c1060940dbd.LIZIZ;
                if (commentEmoji != null) {
                    strLIZIZ = commentEmoji.LIZIZ();
                } else {
                    strLIZIZ = null;
                }
                if (comment != null) {
                    text = comment.getText();
                } else {
                    text = null;
                }
                if (Intrinsics.areEqual(strLIZIZ, text)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onCommentInputPublishFailed, aid = ");
                    if (comment != null) {
                        awemeId2 = comment.getAwemeId();
                    }
                    sb.append(awemeId2);
                    ALog.i("FastEmojiPresenter", StringBuilderCache.release(sb));
                    ((CopyOnWriteArrayList) this.LJIILIIL).remove(c1060940dbd);
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.comment.ui.NormalCommentEditManager, X.InterfaceC1048630dHm
    public final void p3(PublishMobParam param) {
        String strLIZIZ;
        String strLJ;
        Intrinsics.checkNotNullParameter(param, "param");
        C1060940dbd c1060940dbd = (C1060940dbd) CollectionsKt___CollectionsKt.lastOrNull((List) this.LJIILIIL);
        if (c1060940dbd != null) {
            String strLIZIZ2 = null;
            if (!c1060940dbd.LIZLLL) {
                CommentEmoji commentEmoji = c1060940dbd.LIZIZ;
                if (commentEmoji != null) {
                    strLIZIZ = commentEmoji.LIZIZ();
                } else {
                    strLIZIZ = null;
                }
                if (Intrinsics.areEqual(strLIZIZ, param.LJIJI)) {
                    c1060940dbd.LIZLLL = true;
                    CommentEmoji commentEmoji2 = c1060940dbd.LIZIZ;
                    if (commentEmoji2 != null) {
                        strLJ = commentEmoji2.LJ();
                    } else {
                        strLJ = null;
                    }
                    CommentEmoji commentEmoji3 = c1060940dbd.LIZIZ;
                    if (commentEmoji3 != null) {
                        strLIZIZ2 = commentEmoji3.LIZIZ();
                    }
                    LJ(param, true, strLJ, strLIZIZ2, c1060940dbd.LIZJ);
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.comment.ui.NormalCommentEditManager, X.InterfaceC1048630dHm
    public final void n3(Comment comment) {
        String strLIZIZ;
        Intrinsics.checkNotNullParameter(comment, "comment");
        Iterator it = ((CopyOnWriteArrayList) this.LJIILIIL).iterator();
        while (it.hasNext()) {
            C1060940dbd c1060940dbd = (C1060940dbd) it.next();
            if (Intrinsics.areEqual(c1060940dbd.LIZ, comment.getAwemeId())) {
                CommentEmoji commentEmoji = c1060940dbd.LIZIZ;
                Context context = null;
                if (commentEmoji != null) {
                    strLIZIZ = commentEmoji.LIZIZ();
                } else {
                    strLIZIZ = null;
                }
                if (Intrinsics.areEqual(strLIZIZ, comment.getText())) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onCommentInputPublishSuccess, aid = ");
                    sb.append(comment.getAwemeId());
                    sb.append(", content =  ");
                    sb.append(comment.getText());
                    ALog.i("FastEmojiPresenter", StringBuilderCache.release(sb));
                    LJI(c1060940dbd.LIZ, c1060940dbd.LIZIZ, c1060940dbd.LIZJ);
                    ((CopyOnWriteArrayList) this.LJIILIIL).remove(c1060940dbd);
                    InterfaceC1060950dbe interfaceC1060950dbeLIZ = C1055930dTY.LIZ();
                    InterfaceC1049520dJD interfaceC1049520dJD = this.LJIIJJI;
                    if (interfaceC1049520dJD != null) {
                        context = interfaceC1049520dJD.getContext();
                    }
                    interfaceC1060950dbeLIZ.LIZIZ(context, comment);
                    LJII();
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.comment.ui.NormalCommentEditManager, X.InterfaceC1048630dHm
    public final void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        LJIIIIZZ();
        FastCommentEmojiBar fastCommentEmojiBar = this.LJI;
        if (fastCommentEmojiBar != null) {
            fastCommentEmojiBar.setOnEmojiClickListener(new ALambdaS1010S0100000_24(this, 7));
        }
        List<CommentEmoji> listLJFF = LJFF();
        FastCommentEmojiBar fastCommentEmojiBar2 = this.LJI;
        if (fastCommentEmojiBar2 != null) {
            FastCommentEmojiBar.LIZ(fastCommentEmojiBar2, listLJFF);
        }
    }

    public static void LJI(String str, CommentEmoji commentEmoji, int i) {
        if (commentEmoji != null) {
            EventBus.getDefault().post(new C963380b4H(str, i, commentEmoji.LIZJ(), commentEmoji.LIZIZ(), commentEmoji.LJ()));
        }
    }

    public final void LJ(PublishMobParam publishMobParam, boolean z, String str, String str2, int i) {
        String str3;
        String str4;
        publishMobParam.LJ = C1052020dNF.LIZIZ(this.LIZ.LJIIJJI());
        publishMobParam.LJFF = this.LIZ.LJIIJJI();
        publishMobParam.LJIIJJI = this.LIZ.getEnterFrom();
        publishMobParam.LJJLI = "original";
        publishMobParam.LJIIZILJ = 3;
        if (!z) {
            publishMobParam.LJIJI = str2;
        }
        publishMobParam.LJJZ.put("emoji_name", str);
        publishMobParam.LJJZ.put("emoji_position", String.valueOf(i + 1));
        Map<String, String> map = publishMobParam.LJJZ;
        if (z) {
            str3 = ProfileManager.VERSION;
        } else {
            str3 = "0";
        }
        map.put("is_login", str3);
        Map<String, String> map2 = publishMobParam.LJJZ;
        if (Intrinsics.areEqual(publishMobParam.LJFF(), "homepage_video_hotsoon")) {
            str4 = UGCMonitor.TYPE_VIDEO;
        } else {
            str4 = "";
        }
        map2.put("homepage_hot_scene", str4);
        publishMobParam.LJJLIIIJ = "emoji_quicky_input";
        publishMobParam.LJIIIZ = 1;
    }
}
