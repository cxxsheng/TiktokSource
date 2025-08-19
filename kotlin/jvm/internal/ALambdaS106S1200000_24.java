package kotlin.jvm.internal;

import X.C1042500d7t;
import X.C1049880dJn;
import X.C1050070dK6;
import X.C1051360dMB;
import X.C1333960khz;
import X.C197301121g;
import X.InterfaceC1055600dT1;
import X.InterfaceC1061360dcJ;
import X.InterfaceC1094210eTI;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.dux.toast.DuxToastCenterLocation;
import com.bytedance.dux.toast.DuxToastContent;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.DeleteCommentResponse;
import com.ss.android.ugc.aweme.comment.model.ImageSource;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.service.embed.CommentEmbedDataCenter;
import com.ss.android.ugc.aweme.dsp.entrance.DspHelper;
import com.ss.android.ugc.aweme.interaction.mention.feed.viewmodel.MentionFeedEmojiVM;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.SimpleServiceLoadCallback;
import com.ss.android.ugc.aweme.services.composer.FlowPage;
import com.ss.android.ugc.aweme.services.composer.IComposerService;
import com.ss.android.ugc.aweme.services.composer.IFlowResult;
import com.ss.android.ugc.aweme.services.composer.IFlowResultCallback;
import com.ss.android.ugc.aweme.services.composer.flow.result.CommentAlbumFlowResult;
import com.ss.android.ugc.aweme.share.improve.channel.ChallengeQrCodeChannel;
import com.ss.android.ugc.aweme.share.improve.pkg.ChallengeSharePackage;
import com.ss.android.ugc.aweme.utils.FriendsDailyUtils;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes18.dex */
public class ALambdaS106S1200000_24 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS106S1200000_24 aLambdaS106S1200000_24, Object obj) {
        InterfaceC1094210eTI it = (InterfaceC1094210eTI) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        InterfaceC1094210eTI interfaceC1094210eTI = (InterfaceC1094210eTI) aLambdaS106S1200000_24.l1;
        ChallengeSharePackage challengeSharePackage = (ChallengeSharePackage) aLambdaS106S1200000_24.l2;
        return new ChallengeQrCodeChannel(interfaceC1094210eTI, challengeSharePackage.a, aLambdaS106S1200000_24.s0, challengeSharePackage);
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS106S1200000_24 aLambdaS106S1200000_24, Object obj) {
        InterfaceC1094210eTI it = (InterfaceC1094210eTI) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        InterfaceC1094210eTI interfaceC1094210eTI = (InterfaceC1094210eTI) aLambdaS106S1200000_24.l1;
        ChallengeSharePackage challengeSharePackage = (ChallengeSharePackage) aLambdaS106S1200000_24.l2;
        return new ChallengeQrCodeChannel(interfaceC1094210eTI, challengeSharePackage.a, aLambdaS106S1200000_24.s0, challengeSharePackage);
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS106S1200000_24 aLambdaS106S1200000_24, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        Context context = ((InterfaceC1061360dcJ) aLambdaS106S1200000_24.l2).getContext();
        String str = aLambdaS106S1200000_24.s0;
        final InterfaceC1055600dT1 interfaceC1055600dT1 = (InterfaceC1055600dT1) aLambdaS106S1200000_24.l1;
        final InterfaceC1061360dcJ interfaceC1061360dcJ = (InterfaceC1061360dcJ) aLambdaS106S1200000_24.l2;
        execute.asyncService(context, str, new SimpleServiceLoadCallback() { // from class: X.0djc
            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onLoad(AsyncAVService service, long j) {
                Intrinsics.checkNotNullParameter(service, "service");
                IComposerService iComposerServiceComposerService = service.uiService().composerService();
                final InterfaceC1055600dT1 interfaceC1055600dT12 = interfaceC1055600dT1;
                final InterfaceC1061360dcJ interfaceC1061360dcJ2 = interfaceC1061360dcJ;
                iComposerServiceComposerService.registerFlowControlCallback(new IFlowResultCallback() { // from class: X.0dcH
                    @Override // com.ss.android.ugc.aweme.services.composer.IFlowResultCallback
                    public final String getCallbackTag() {
                        return "CommentImagePresenter.callback";
                    }

                    @Override // com.ss.android.ugc.aweme.services.composer.IFlowResultCallback
                    public final void onResult(String str2, FlowPage flowPage, String actionTag, boolean z, int i, IFlowResult iFlowResult, String mediaSource) {
                        Intrinsics.checkNotNullParameter(flowPage, "flowPage");
                        Intrinsics.checkNotNullParameter(actionTag, "actionTag");
                        Intrinsics.checkNotNullParameter(mediaSource, "mediaSource");
                        if (z) {
                            if (flowPage == FlowPage.ALBUM && Intrinsics.areEqual(actionTag, "CommentFlowControlNextService") && (iFlowResult instanceof CommentAlbumFlowResult)) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("OpenAlbumResultCallback#multi: ");
                                CommentAlbumFlowResult commentAlbumFlowResult = (CommentAlbumFlowResult) iFlowResult;
                                sb.append(commentAlbumFlowResult.getResult());
                                C1053000dOp.LJI(StringBuilderCache.release(sb));
                                List<MediaModel> result = commentAlbumFlowResult.getResult();
                                boolean z2 = result instanceof Collection;
                                if (!z2 || !result.isEmpty()) {
                                    Iterator<T> it = result.iterator();
                                    while (true) {
                                        if (!it.hasNext()) {
                                            break;
                                        }
                                        if (((MediaModel) it.next()).isVideoType()) {
                                            if (!z2 || !result.isEmpty()) {
                                                Iterator<T> it2 = result.iterator();
                                                while (it2.hasNext()) {
                                                    if (!((MediaModel) it2.next()).isVideoType()) {
                                                        return;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                interfaceC1055600dT12.LIZ(result, ImageSource.PICTURE, commentAlbumFlowResult);
                                C1031250cpk.LIZ(new C1031980cqv(interfaceC1061360dcJ2.getEventType(), interfaceC1061360dcJ2.LJIIJJI(), "album"));
                            }
                            if (flowPage == FlowPage.EDITOR && Intrinsics.areEqual(actionTag, "comment_camera_edit_flow") && (iFlowResult instanceof CommentAlbumFlowResult)) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("OpenAlbumResultCallback#camera: ");
                                CommentAlbumFlowResult commentAlbumFlowResult2 = (CommentAlbumFlowResult) iFlowResult;
                                sb2.append(commentAlbumFlowResult2.getResult());
                                C1053000dOp.LJI(StringBuilderCache.release(sb2));
                                interfaceC1055600dT12.LIZ(commentAlbumFlowResult2.getResult(), ImageSource.CAMERA, commentAlbumFlowResult2);
                            }
                        }
                    }
                });
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS106S1200000_24 aLambdaS106S1200000_24, Object obj) {
        if (!((Boolean) obj).booleanValue()) {
            String str = aLambdaS106S1200000_24.s0;
            Activity activity = (Activity) aLambdaS106S1200000_24.l1;
            C1333960khz.LJI(str, activity, activity.getResources().getString(R.string.__res_0x7f118287), false, false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS106S1200000_24 aLambdaS106S1200000_24, Object obj) {
        boolean z;
        C1050070dK6 c1050070dK6LIZIZ;
        DeleteCommentResponse it = (DeleteCommentResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.setCid(aLambdaS106S1200000_24.s0);
        C1049880dJn c1049880dJn = ((CommentEmbedDataCenter) aLambdaS106S1200000_24.l2).LIZIZ;
        String groupId = ((CommentRoot) aLambdaS106S1200000_24.l1).LIZ;
        String cid = aLambdaS106S1200000_24.s0;
        c1049880dJn.getClass();
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        Intrinsics.checkNotNullParameter(cid, "cid");
        List<Comment> list = c1049880dJn.LIZ.get(groupId);
        if (list != null) {
            if (C197301121g.LIZIZ(list, new ALambdaS52S1000000_1(cid, 6))) {
                z = true;
            } else {
                z = false;
                if (list != null) {
                }
                if (z && (c1050070dK6LIZIZ = ((CommentEmbedDataCenter) aLambdaS106S1200000_24.l2).LIZIZ(((CommentRoot) aLambdaS106S1200000_24.l1).LIZ)) != null) {
                    c1050070dK6LIZIZ.LIZLLL = RangesKt___RangesKt.coerceAtLeast(c1050070dK6LIZIZ.LIZLLL - 1, 0);
                }
            }
            if (list.isEmpty()) {
                c1049880dJn.LIZ.remove(groupId);
            }
            if (z) {
                c1050070dK6LIZIZ.LIZLLL = RangesKt___RangesKt.coerceAtLeast(c1050070dK6LIZIZ.LIZLLL - 1, 0);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS106S1200000_24 aLambdaS106S1200000_24, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("after login success = ");
        sb.append(zBooleanValue);
        ALog.i("LunaShareDailyChannel", StringBuilderCache.release(sb));
        if (zBooleanValue) {
            FriendsDailyUtils.INSTANCE.getClass();
            if (FriendsDailyUtils.LIZ()) {
                ALog.i("LunaShareDailyChannel", "can not share as enableFilterBusinessAccount");
                DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
                FragmentActivity fragmentActivity = (FragmentActivity) aLambdaS106S1200000_24.l1;
                String string = fragmentActivity.getString(R.string.__res_0x7f111c61);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                duxToastV2.LJFF(fragmentActivity, new DuxToastContent.DuxToastTextContent(string), null, new DuxToastCenterLocation(0, 0), 3000, true, false, false);
            } else {
                ALog.i("LunaShareDailyChannel", "share success");
                DspHelper.LJIIJ().LJI((FragmentActivity) aLambdaS106S1200000_24.l1, aLambdaS106S1200000_24.s0, (Bundle) aLambdaS106S1200000_24.l2);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$3(kotlin.jvm.internal.ALambdaS106S1200000_24 r6, java.lang.Object r7) {
        /*
            com.ss.android.ugc.aweme.im.service.model.AwemeEmojiReplyResponse r7 = (com.ss.android.ugc.aweme.im.service.model.AwemeEmojiReplyResponse) r7
            java.lang.Object r0 = r6.l2
            com.ss.android.ugc.aweme.interaction.mention.feed.viewmodel.MentionFeedEmojiVM r0 = (com.ss.android.ugc.aweme.interaction.mention.feed.viewmodel.MentionFeedEmojiVM) r0
            kotlin.jvm.internal.Intrinsics.checkNotNull(r7)
            r0.getClass()
            java.util.List r0 = r7.getEmojiList()
            r4 = 3
            if (r0 == 0) goto L53
            java.util.List r1 = kotlin.collections.CollectionsKt.take(r0, r4)
            if (r1 == 0) goto L53
            java.util.ArrayList r5 = new java.util.ArrayList
            r0 = 10
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r1, r0)
            r5.<init>(r0)
            java.util.Iterator r3 = r1.iterator()
        L28:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L4d
            java.lang.Object r2 = r3.next()
            java.lang.String r2 = (java.lang.String) r2
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r0 = 91
            r1.append(r0)
            r1.append(r2)
            r0 = 93
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r5.add(r0)
            goto L28
        L4d:
            java.util.List r3 = kotlin.collections.CollectionsKt.toMutableList(r5)
            if (r3 != 0) goto L58
        L53:
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
        L58:
            int r0 = r3.size()
            if (r0 >= r4) goto L76
            java.util.List<java.lang.String> r0 = com.ss.android.ugc.aweme.interaction.mention.feed.viewmodel.MentionFeedEmojiVM.c
            java.util.List r2 = kotlin.collections.CollectionsKt.shuffled(r0)
            int r0 = r3.size()
            int r4 = r4 - r0
            r1 = 0
        L6a:
            if (r1 >= r4) goto L76
            java.lang.Object r0 = r2.get(r1)
            r3.add(r0)
            int r1 = r1 + 1
            goto L6a
        L76:
            java.lang.Object r0 = r6.l2
            com.ss.android.ugc.aweme.interaction.mention.feed.viewmodel.MentionFeedEmojiVM r0 = (com.ss.android.ugc.aweme.interaction.mention.feed.viewmodel.MentionFeedEmojiVM) r0
            java.util.Map<java.lang.String, java.util.List<java.lang.String>> r1 = r0.a
            java.lang.String r0 = r6.s0
            r1.put(r0, r3)
            X.01U7 r2 = new X.01U7
            java.lang.Object r1 = r6.l1
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            java.lang.String r0 = r6.s0
            r2.<init>()
            com.ss.android.ugc.aweme.utils.FamiliarFeedCommonExtensionsKt.LIZIZ(r2)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS106S1200000_24.invoke$3(kotlin.jvm.internal.ALambdaS106S1200000_24, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS106S1200000_24(MentionFeedEmojiVM mentionFeedEmojiVM, MentionFeedEmojiVM mentionFeedEmojiVM2, String str, Function2<? super String, ? super List<String>, Unit> function2) {
        super(1);
        this.$t = function2;
        this.l2 = mentionFeedEmojiVM;
        this.s0 = mentionFeedEmojiVM2;
        this.l1 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS106S1200000_24(InterfaceC1094210eTI interfaceC1094210eTI, ChallengeSharePackage challengeSharePackage, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = interfaceC1094210eTI;
        this.l2 = challengeSharePackage;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS106S1200000_24(String str, Activity activity, C1042500d7t c1042500d7t, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = activity;
        this.l2 = c1042500d7t;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS106S1200000_24(FragmentActivity fragmentActivity, String str, Bundle bundle, int i) {
        super(1);
        this.$t = i;
        this.l1 = fragmentActivity;
        this.s0 = str;
        this.l2 = bundle;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS106S1200000_24(String str, String str2, CommentEmbedDataCenter commentEmbedDataCenter, CommentRoot<C1051360dMB> commentRoot) {
        super(1);
        this.$t = commentRoot;
        this.s0 = str;
        this.l2 = str2;
        this.l1 = commentEmbedDataCenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS106S1200000_24(InterfaceC1061360dcJ interfaceC1061360dcJ, String str, InterfaceC1055600dT1 interfaceC1055600dT1, int i) {
        super(1);
        this.$t = i;
        this.l2 = interfaceC1061360dcJ;
        this.s0 = str;
        this.l1 = interfaceC1055600dT1;
    }
}
