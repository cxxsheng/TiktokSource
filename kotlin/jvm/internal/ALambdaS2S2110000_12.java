package kotlin.jvm.internal;

import X.C0JXG;
import X.C538050Kwi;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.MediaStore;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.hybrid_impl.lynx.ui.GamecpCGLynxView;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.hotspot.ab.HotSpotShootSameAIStyleAB;
import com.ss.android.ugc.aweme.im.IMRecognizeSenseEntryData;
import com.ss.android.ugc.aweme.services.composer.edit.InfiniComposerDSL;
import com.ss.android.ugc.aweme.services.composer.publish.PublishComposerDsl;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoSegments;
import com.ss.android.ugc.aweme.shortvideo.ui.TimeSpeedModelExtension;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class ALambdaS2S2110000_12 extends Lambda implements Function1 {
    public final int $t;
    public Object l2;
    public String s0;
    public String s1;
    public boolean z3;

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

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS2S2110000_12 aLambdaS2S2110000_12, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((C0JXG) aLambdaS2S2110000_12.l2).getClass();
        throw null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS2S2110000_12 aLambdaS2S2110000_12, Object obj) {
        final Bitmap it = (Bitmap) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        TokenCert tokenCert = C538050Kwi.LIZ;
        final Context context = ((GamecpCGLynxView) aLambdaS2S2110000_12.l2).getLynxContext().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        final String savePath = aLambdaS2S2110000_12.s1;
        Intrinsics.checkNotNull(savePath);
        final String saveName = aLambdaS2S2110000_12.s0;
        Intrinsics.checkNotNull(saveName);
        final boolean z = aLambdaS2S2110000_12.z3;
        Intrinsics.checkNotNullParameter(savePath, "savePath");
        Intrinsics.checkNotNullParameter(saveName, "saveName");
        Observable observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: com.bytedance.android.gamecp.common.utils.ImageSaveUtils$saveBitmapToLocal$1
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(final ObservableEmitter<Pair<String, String>> emitter) throws Throwable {
                String string;
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("gm_share/");
                sb.append(savePath);
                String savePath2 = StringBuilderCache.release(sb);
                TokenCert tokenCert2 = C538050Kwi.LIZ;
                Context context2 = context;
                Bitmap bitmap = it;
                String saveName2 = saveName;
                Intrinsics.checkNotNullParameter(context2, "context");
                Intrinsics.checkNotNullParameter(bitmap, "bitmap");
                Intrinsics.checkNotNullParameter(savePath2, "savePath");
                Intrinsics.checkNotNullParameter(saveName2, "saveName");
                File file = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(context2), savePath2);
                if (!file.exists()) {
                    file.mkdirs();
                }
                File file2 = new File(file, saveName2);
                FileOutputStream fileOutputStream = new FileOutputStream(file2);
                Throwable th = null;
                Throwable th2 = null;
                string = null;
                String string2 = null;
                try {
                    bitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
                    CloseableKt.closeFinally(fileOutputStream, null);
                    Uri uriFromFile = Uri.fromFile(file2);
                    if (uriFromFile != null) {
                        string = uriFromFile.toString();
                    } else {
                        string = null;
                    }
                    Pair pair = TuplesKt.to(string, file2);
                    final String str = (String) pair.getFirst();
                    File cacheFile = (File) pair.getSecond();
                    it.recycle();
                    if (z) {
                        if (Build.VERSION.SDK_INT >= 29) {
                            Context context3 = context;
                            String saveName3 = saveName;
                            Intrinsics.checkNotNullParameter(context3, "context");
                            Intrinsics.checkNotNullParameter(cacheFile, "cacheFile");
                            Intrinsics.checkNotNullParameter(saveName3, "saveName");
                            if (cacheFile.exists()) {
                                ContentValues contentValues = new ContentValues();
                                contentValues.put("_display_name", saveName3);
                                contentValues.put("mime_type", "image/png");
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append(Environment.DIRECTORY_PICTURES);
                                sb2.append('/');
                                sb2.append(savePath2);
                                contentValues.put("relative_path", StringBuilderCache.release(sb2));
                                contentValues.put("is_pending", (Integer) 1);
                                ContentResolver contentResolver = context3.getContentResolver();
                                Uri uriCom_ss_android_ugc_aweme_lancet_FileLancet_insert_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_insert = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_insert_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_insert(contentResolver, MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues);
                                if (uriCom_ss_android_ugc_aweme_lancet_FileLancet_insert_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_insert != null) {
                                    OutputStream outputStreamOpenOutputStream = contentResolver.openOutputStream(uriCom_ss_android_ugc_aweme_lancet_FileLancet_insert_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_insert);
                                    if (outputStreamOpenOutputStream != null) {
                                        try {
                                            FileInputStream fileInputStream = new FileInputStream(cacheFile);
                                            try {
                                                ByteStreamsKt.copyTo$default(fileInputStream, outputStreamOpenOutputStream, 0, 2, null);
                                                CloseableKt.closeFinally(fileInputStream, null);
                                                CloseableKt.closeFinally(outputStreamOpenOutputStream, null);
                                            } finally {
                                                th = th;
                                            }
                                        } catch (Throwable th3) {
                                            try {
                                                CatcherTrace.reportThrowable(th3, "c.b.a.g.com.ut.ImageSaveUtils", "saveImageToMediaByCache", "java/lang/Throwable", ProfileManager.VERSION);
                                            } catch (Throwable th4) {
                                                th = th4;
                                            }
                                            try {
                                                throw th3;
                                            } catch (Throwable th5) {
                                                th = th5;
                                                th2 = th3;
                                                CloseableKt.closeFinally(outputStreamOpenOutputStream, th2);
                                                throw th;
                                            }
                                        }
                                    }
                                    contentValues.clear();
                                    contentValues.put("is_pending", (Integer) 0);
                                    GlobalProxyLancet.com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_update(contentResolver, uriCom_ss_android_ugc_aweme_lancet_FileLancet_insert_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_insert, contentValues, null, null);
                                    string2 = uriCom_ss_android_ugc_aweme_lancet_FileLancet_insert_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_insert.toString();
                                }
                            }
                            emitter.onNext(new Pair<>(str, string2));
                            emitter.onComplete();
                            return;
                        }
                        C538050Kwi.LIZ(context, cacheFile, savePath2, saveName, new Function1<String, Unit>() { // from class: com.bytedance.android.gamecp.common.utils.ImageSaveUtils$saveBitmapToLocal$1.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(String str2) {
                                emitter.onNext(new Pair<>(str, str2));
                                emitter.onComplete();
                                return Unit.INSTANCE;
                            }
                        });
                        return;
                    }
                    emitter.onNext(new Pair<>(str, null));
                    emitter.onComplete();
                } finally {
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
        return observableCreate;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS2S2110000_12 aLambdaS2S2110000_12, Object obj) {
        int iIntValue;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("status", !aLambdaS2S2110000_12.z3 ? 1 : 0);
        if (!aLambdaS2S2110000_12.z3) {
            Integer num = (Integer) aLambdaS2S2110000_12.l2;
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = Integer.MIN_VALUE;
            }
            creativeMobEvent.appendParam("error_code", iIntValue);
            String str = aLambdaS2S2110000_12.s1;
            if (str == null) {
                str = "unknown error msg";
            }
            creativeMobEvent.appendParam("error_msg", str);
        } else {
            creativeMobEvent.appendParam("album_id", aLambdaS2S2110000_12.s0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS2S2110000_12 aLambdaS2S2110000_12, Object obj) {
        int iIntValue;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("status", !aLambdaS2S2110000_12.z3 ? 1 : 0);
        creativeMobEvent.appendParam("album_id", aLambdaS2S2110000_12.s0);
        if (!aLambdaS2S2110000_12.z3) {
            Integer num = (Integer) aLambdaS2S2110000_12.l2;
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = Integer.MIN_VALUE;
            }
            creativeMobEvent.appendParam("error_code", iIntValue);
            String str = aLambdaS2S2110000_12.s1;
            if (str == null) {
                str = "unknown error msg";
            }
            creativeMobEvent.appendParam("error_msg", str);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS2S2110000_12 aLambdaS2S2110000_12, Object obj) {
        PublishComposerDsl publish = (PublishComposerDsl) obj;
        Intrinsics.checkNotNullParameter(publish, "$this$publish");
        publish.hotspot(new ALambdaS22S2000000_12(aLambdaS2S2110000_12.s1, aLambdaS2S2110000_12.s0, 12));
        if (HotSpotShootSameAIStyleAB.LIZ()) {
            List list = (List) aLambdaS2S2110000_12.l2;
            if (list != null && !list.isEmpty()) {
                publish.challenge(new ALambdaS896S0100000_12((List) aLambdaS2S2110000_12.l2, (List<String>) 355));
            } else {
                String str = aLambdaS2S2110000_12.s1;
                if (str != null && str.length() != 0) {
                    publish.text(new ALambdaS63S1000000_12(aLambdaS2S2110000_12.s1, 81));
                }
            }
        }
        publish.landingStrategy(new ALambdaS22S0010000_12(aLambdaS2S2110000_12.z3, 6));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS2S2110000_12 aLambdaS2S2110000_12, Object obj) {
        InfiniComposerDSL infiniEditor = (InfiniComposerDSL) obj;
        Intrinsics.checkNotNullParameter(infiniEditor, "$this$infiniEditor");
        if (aLambdaS2S2110000_12.z3) {
            ShortVideoContext shortVideoContext = (ShortVideoContext) aLambdaS2S2110000_12.l2;
            Intrinsics.checkNotNullParameter(shortVideoContext, "<this>");
            ShortVideoSegments shortVideoSegmentsLIZLLL = shortVideoContext.LIZLLL();
            Intrinsics.checkNotNullExpressionValue(shortVideoSegmentsLIZLLL, "getAllShootingSegments(...)");
            Iterator<TimeSpeedModelExtension> it = shortVideoSegmentsLIZLLL.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (!TextUtils.isEmpty(it.next().getStickerId())) {
                        infiniEditor.music(new ALambdaS896S0100000_12((ShortVideoContext) aLambdaS2S2110000_12.l2, 950));
                        break;
                    }
                } else {
                    infiniEditor.music(AFLambdaS365S0000000_12.get$arr$(844));
                    break;
                }
            }
        }
        infiniEditor.instance(new ALambdaS22S2000000_12(aLambdaS2S2110000_12.s1, aLambdaS2S2110000_12.s0, 29));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS2S2110000_12 aLambdaS2S2110000_12, Object obj) {
        String str;
        String str2;
        Map<String, String> feParams;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        IMRecognizeSenseEntryData iMRecognizeSenseEntryData = (IMRecognizeSenseEntryData) aLambdaS2S2110000_12.l2;
        if (iMRecognizeSenseEntryData == null || (feParams = iMRecognizeSenseEntryData.getFeParams()) == null || (str = feParams.get("activity_enter_from")) == null) {
            str = "";
        }
        creativeMobEvent.appendParam("activity_enter_from", str);
        creativeMobEvent.appendParam("action_type", aLambdaS2S2110000_12.s0);
        creativeMobEvent.appendParam("content_source", aLambdaS2S2110000_12.s1);
        if (aLambdaS2S2110000_12.z3) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        creativeMobEvent.appendParam("if_pass", str2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS2S2110000_12(boolean z, Integer num, String str, String str2, int i) {
        super(1);
        this.$t = i;
        this.z3 = z;
        this.l2 = num;
        this.s1 = str;
        this.s0 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS2S2110000_12(boolean z, String str, Integer num, String str2, int i) {
        super(1);
        this.$t = i;
        this.z3 = z;
        this.s0 = str;
        this.l2 = num;
        this.s1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS2S2110000_12(boolean z, ShortVideoContext shortVideoContext, String str, String str2, int i) {
        super(1);
        this.$t = i;
        this.z3 = z;
        this.l2 = shortVideoContext;
        this.s1 = str;
        this.s0 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS2S2110000_12(GamecpCGLynxView gamecpCGLynxView, String str, String str2, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l2 = gamecpCGLynxView;
        this.s1 = str;
        this.s0 = str2;
        this.z3 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS2S2110000_12(C0JXG c0jxg, String str, String str2, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l2 = c0jxg;
        this.s0 = str;
        this.s1 = str2;
        this.z3 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS2S2110000_12(IMRecognizeSenseEntryData iMRecognizeSenseEntryData, String str, String str2, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l2 = iMRecognizeSenseEntryData;
        this.s0 = str;
        this.s1 = str2;
        this.z3 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS2S2110000_12(List list, List<String> list2, String str, String str2, boolean z) {
        super(1);
        this.$t = z ? 1 : 0;
        this.l2 = list;
        this.s1 = list2;
        this.s0 = str;
        this.z3 = str2;
    }
}
