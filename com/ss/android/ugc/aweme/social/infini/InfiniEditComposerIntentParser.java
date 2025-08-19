package com.ss.android.ugc.aweme.social.infini;

import android.content.Context;
import android.content.Intent;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.ICallbackService;
import com.ss.android.ugc.aweme.services.composer.common.BizDataCompat;
import com.ss.android.ugc.aweme.services.composer.common.Callback;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.publish.IntentCallback;
import com.ss.android.ugc.aweme.shortvideo.WorkSpace.Workspace;
import com.ss.ugc.aweme.EditorComposer;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.creation.DataConfig;
import io.reactivex.disposables.CompositeDisposable;
import java.util.UUID;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class InfiniEditComposerIntentParser {
    public final Context LIZ;
    public final Creation LIZIZ;
    public final Pair<Integer, Integer> LIZJ;
    public final boolean LIZLLL;
    public final EditorComposer LJ;
    public final BizDataCompat LJFF;
    public final String LJI;
    public final Intent LJII;
    public final DataConfig LJIIIIZZ;

    /* JADX WARN: Removed duplicated region for block: B:58:0x0191  */
    /* JADX WARN: Type inference failed for: r0v18, types: [T, kotlinx.coroutines.Job] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(kotlin.coroutines.Continuation<? super android.content.Intent> r21) {
        /*
            Method dump skipped, instructions count: 416
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.social.infini.InfiniEditComposerIntentParser.LIZ(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public InfiniEditComposerIntentParser(Context context, Creation creation, Workspace workspace, CompositeDisposable disposes, Pair<Integer, Integer> canvasSize, boolean z) {
        BizDataCompat bizDataCompat;
        String string;
        String callbackBusinessId;
        IntentCallback intentCallback;
        BizDataCompat bizDataCompat2;
        IntentCallback intentCallback2;
        Intent intentDefaultIntent;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(creation, "creation");
        Intrinsics.checkNotNullParameter(workspace, "workspace");
        Intrinsics.checkNotNullParameter(disposes, "disposes");
        Intrinsics.checkNotNullParameter(canvasSize, "canvasSize");
        this.LIZ = context;
        this.LIZIZ = creation;
        this.LIZJ = canvasSize;
        this.LIZLLL = z;
        EditorComposer infiniEditor = creation.getInfiniEditor();
        Intrinsics.checkNotNull(infiniEditor);
        this.LJ = infiniEditor;
        BizData bizData = creation.getBizData();
        Intent intentDefaultIntent2 = null;
        if (bizData instanceof BizDataCompat) {
            bizDataCompat = (BizDataCompat) bizData;
        } else {
            bizDataCompat = null;
        }
        this.LJFF = bizDataCompat;
        BizData bizData2 = creation.getBizData();
        if (bizData2 == null || (string = bizData2.getCreationId()) == null) {
            string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        }
        this.LJI = string;
        Callback callback = creation.getCallback();
        if (callback != null && (intentCallback2 = callback.getIntentCallback()) != null && (intentDefaultIntent = intentCallback2.defaultIntent()) != null) {
            intentDefaultIntent2 = intentDefaultIntent;
        } else {
            ICallbackService iCallbackServiceCallbackService = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).composerService().callbackService();
            BizData bizData3 = creation.getBizData();
            if ((bizData3 instanceof BizDataCompat) && (bizDataCompat2 = (BizDataCompat) bizData3) != null) {
                callbackBusinessId = bizDataCompat2.getCallbackBusinessId();
            } else {
                callbackBusinessId = null;
            }
            Callback callback2 = iCallbackServiceCallbackService.getCallback(callbackBusinessId);
            if (callback2 != null && (intentCallback = callback2.getIntentCallback()) != null) {
                intentDefaultIntent2 = intentCallback.defaultIntent();
            }
        }
        this.LJII = intentDefaultIntent2;
        this.LJIIIIZZ = creation.getDataConfig();
    }
}
