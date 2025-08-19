package com.ss.android.ugc.aweme.draft;

import O.O;
import X.C0GFS;
import X.C0TS0;
import X.C1G59;
import X.C2268221DjV;
import X.C620802Nn;
import X.C756580TfJ;
import android.content.Context;
import android.content.Intent;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.draft.DraftMonitorLog;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.InfiniProjectDraftData;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.tools.draft.service.DraftMobService;
import com.ss.android.ugc.aweme.tools.draft.service.DraftServiceOld;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.ALambdaS23S0000100_18;
import kotlin.jvm.internal.ALambdaS543S0200000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes11.dex */
public final class DraftMonitorLog {
    public static long LIZ;
    public static long LIZIZ;
    public static long LIZJ;
    public static long LIZLLL;
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(71));
    public static final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(72));

    public static Keva LJIIIZ() {
        return (Keva) LJ.getValue();
    }

    @JvmStatic
    public static final void LIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        C1G59.LJIILJJIL(C0GFS.LIZIZ, "CheckPoint", msg);
    }

    @JvmStatic
    public static final void LIZIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        C1G59.LJIILJJIL(C0GFS.LIZIZ, "DraftMonitor", msg);
    }

    @JvmStatic
    public static final void LJI(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        C1G59.LJII(C0GFS.LIZIZ, "DraftMonitor", msg);
    }

    @JvmStatic
    public static final void LJIILLIIL(Throwable th) {
        C1G59.LJII(C0GFS.LIZIZ, "DraftMonitor", th.getMessage());
    }

    public static void LJFF(String keyMessage) {
        Intrinsics.checkNotNullParameter(keyMessage, "keyMessage");
        C2268221DjV.LIZ().LJJJZ();
        DraftMobService.LIZ.LJIIJ(keyMessage, null, "infini_edit", "START_ACTIVITY");
    }

    public static void LJIIL(long j) {
        if (LIZ > 0 && LIZIZ > 0) {
            CreativeMonitorExperiment.LJII("draft_to_edit_monitor", new ALambdaS23S0000100_18(j, 0));
            LIZ = 0L;
            LIZIZ = 0L;
        }
        LIZLLL = j;
    }

    public static void LJ(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        if (intent.getBooleanExtra("isFromDraft", false)) {
            intent.putExtra("extra_need_mob_draft_to_edt", true);
            C2268221DjV.LIZ().LJJJZ();
            DraftMobService.LIZ.LJIIJ(null, null, "image_edit", "START_ACTIVITY");
        }
    }

    public static String LJII(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        try {
            Matcher matcher = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("[a-f0-9]{8}(-[a-f0-9]{4}){3}-[a-f0-9]{12}").matcher(path);
            if (!matcher.find()) {
                return "";
            }
            String strSubstring = path.substring(matcher.start(), matcher.end());
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return strSubstring;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.dr.dra14", "gcreid", "java/lang/Exception", ProfileManager.VERSION);
            CreativeMonitorExperiment creativeMonitorExperiment = CreativeMonitorExperiment.LIZ;
            EnsureManager.ensureNotReachHere(e, "creation_jdk_17_marcher");
            return "";
        }
    }

    @JvmStatic
    public static final void LJIIJJI(final String str) {
        String currentUserID = C2268221DjV.LIZ().getAccountService().getCurrentUserID();
        if (currentUserID == null || currentUserID.length() == 0 || str == null) {
            return;
        }
        try {
            C2268221DjV.LIZ().LJJIIZ();
            DraftServiceOld draftServiceOld = DraftServiceOld.LIZ;
            C756580TfJ.LIZ.execute(new Runnable() { // from class: X.0GhK
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Lazy lazy = DraftMonitorLog.LJFF;
                    Set<String> stringSet = ((Keva) lazy.getValue()).getStringSet(C2268221DjV.LIZ().getAccountService().getCurrentUserID(), SetsKt__SetsKt.emptySet());
                    stringSet.remove(str);
                    ((Keva) lazy.getValue()).storeStringSet(C2268221DjV.LIZ().getAccountService().getCurrentUserID(), stringSet);
                }
            });
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.dr.dra14", "remdel11dr", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public static String LJIIIIZZ(AwemeDraft awemeDraft) {
        List<InfiniPackData> packData;
        Intrinsics.checkNotNullParameter(awemeDraft, "awemeDraft");
        boolean z = false;
        InfiniProjectData infiniProjectData = null;
        if (awemeDraft.LLJILJILJ()) {
            File file = new File(C2268221DjV.LIZ().LIZ().getFileProvider().LIZJ(null));
            String originFilePathBeforeCheck = awemeDraft.LJJL().getImageAlbumItems().get(0).getOriginalImageInfo().getOriginFilePathBeforeCheck();
            new StringBuilder();
            return LJII(StringsKt__StringsKt.removePrefix(originFilePathBeforeCheck, (CharSequence) O.C(file.getAbsolutePath(), File.separator)));
        }
        try {
            if (awemeDraft.LLJILLL()) {
                InfiniProjectDraftData infiniProjectDraftDataLJJLIIIIJ = awemeDraft.LJJLIIIIJ();
                if (infiniProjectDraftDataLJJLIIIIJ instanceof InfiniProjectData) {
                    infiniProjectData = (InfiniProjectData) infiniProjectDraftDataLJJLIIIIJ;
                }
                if (infiniProjectData != null && (packData = infiniProjectData.getPackData()) != null) {
                    Iterator<T> it = packData.iterator();
                    while (it.hasNext()) {
                        Iterator<T> it2 = ((InfiniPackData) it.next()).getOriginDataList().iterator();
                        if (it2.hasNext()) {
                            InfiniClipOriginalData infiniClipOriginalData = (InfiniClipOriginalData) it2.next();
                            if (infiniClipOriginalData.getDraftDirFilePath().length() == 0) {
                                z = true;
                            }
                            if (z) {
                                return "";
                            }
                            return LJII(infiniClipOriginalData.getDraftDirFilePath());
                        }
                    }
                }
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.dr.dra14", "gimdrcreid", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        String strLJJIII = awemeDraft.LJJIII();
        Intrinsics.checkNotNullExpressionValue(strLJJIII, "getCreationId(...)");
        return strLJJIII;
    }

    @JvmStatic
    public static final void LJIILIIL(Context context, Function0<Unit> function0) {
        if (context == null) {
            return;
        }
        C620802Nn.LIZ(new ALambdaS543S0200000_18(context, (Context) function0, (Function0<Unit>) 1));
    }

    @JvmStatic
    public static final void LJIILJJIL(Context ctx, C0TS0 clickListener) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        C620802Nn.LIZ(new ALambdaS543S0200000_18(ctx, clickListener, 2));
    }

    @JvmStatic
    public static final void LJIILL(String str, String stage) {
        Intrinsics.checkNotNullParameter(stage, "stage");
        if (str == null) {
            return;
        }
        try {
            String string = LJIIIZ().getString(str, "");
            if (string.length() > 50) {
                Intrinsics.checkNotNull(string);
                String strRemovePrefix = StringsKt__StringsKt.removePrefix(string, (CharSequence) "|");
                string = StringsKt__StringsKt.removeRange((CharSequence) strRemovePrefix, new IntRange(0, StringsKt__StringsKt.indexOf$default((CharSequence) strRemovePrefix, "|", 0, false, 6, (Object) null))).toString();
            }
            StringBuilder sb = new StringBuilder(string);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append('|');
            sb2.append(stage);
            sb.append(StringBuilderCache.release(sb2));
            LJIIIZ().storeString(str, sb.toString());
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.dr.dra14", "sto1drlifcy", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public static void LJIIJ(final TextView textView, String str, Pair pair) {
        SpannableString spannableString = new SpannableString(str);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ClickableSpan() { // from class: X.0538
            public final /* synthetic */ String a = "#04498D";

            @Override // android.text.style.ClickableSpan
            public final void onClick(View view) {
                Intrinsics.checkNotNullParameter(view, "view");
                SmartRouter.buildRoute(textView.getContext(), "https://lf26-cdn-tos.draftstatic.com/obj/ies-hotsoon-draft/draft-reedit-guide/draft-reedit-guide.html").open();
            }

            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public final void updateDrawState(TextPaint textPaint) {
                Intrinsics.checkNotNullParameter(textPaint, "textPaint");
                textPaint.setUnderlineText(true);
                textPaint.setFakeBoldText(true);
                String str2 = this.a;
                if (str2 != null && !StringsKt__StringsKt.isBlank(str2)) {
                    textPaint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(this.a));
                }
            }
        }, ((Number) pair.getFirst()).intValue(), ((Number) pair.getSecond()).intValue(), 33);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        textView.setText(spannableString, TextView.BufferType.SPANNABLE);
    }

    @JvmStatic
    public static final void LIZLLL(Intent intent, CreationData creationData, String step) {
        Intrinsics.checkNotNullParameter(step, "step");
        if (intent == null) {
            C2268221DjV.LIZ().LJJJZ();
            DraftMobService.LIZ.LJIIJ("intentNull", null, "infini_edit", step);
        } else if (creationData != null && creationData.fromDraft()) {
            C2268221DjV.LIZ().LJJJZ();
            DraftMobService.LIZ.LJIIJ(null, creationData.getEditContextModel().getCreationId(), "infini_edit", step);
        } else {
            C2268221DjV.LIZ().LJJJZ();
            DraftMobService.LIZ.LJIIJ("modelNull", null, "infini_edit", step);
        }
    }

    @JvmStatic
    public static final void LIZJ(Intent intent, String str, VideoPublishEditModel videoPublishEditModel, String scene, String step) {
        boolean z;
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(step, "step");
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            C2268221DjV.LIZ().LJJJZ();
            DraftMobService.LIZ.LJIIJ(str, null, scene, step);
            return;
        }
        if (intent == null) {
            C2268221DjV.LIZ().LJJJZ();
            DraftMobService.LIZ.LJIIJ("intentNull", null, scene, step);
        } else if (intent.getBooleanExtra("extra_need_mob_draft_to_edt", false)) {
            if (videoPublishEditModel != null) {
                C2268221DjV.LIZ().LJJJZ();
                DraftMobService.LIZ.LJIIJ(null, videoPublishEditModel.getEditContextModel().getCreationId(), scene, step);
            } else {
                C2268221DjV.LIZ().LJJJZ();
                DraftMobService.LIZ.LJIIJ("modelNull", null, scene, step);
            }
        }
    }
}
