package kotlin.jvm.internal;

import X.C0KPR;
import X.C1745020vOz;
import X.C2239091Cdc;
import X.C2376081Ht5;
import X.C559630LqQ;
import android.app.Activity;
import android.os.Build;
import android.os.Environment;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.filescan.FileDownloadAndScanViewModel;
import java.io.File;
import java.io.FileInputStream;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public class ALambdaS633S0200000_12 extends Lambda implements Function3 {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2, obj3);
            case 1:
                return invoke$1(this, obj, obj2, obj3);
            case 2:
                return invoke$2(this, obj, obj2, obj3);
            case 3:
                return invoke$3(this, obj, obj2, obj3);
            case 4:
                return invoke$4(this, obj, obj2, obj3);
            case 5:
                return invoke$5(this, obj, obj2, obj3);
            case 6:
                return invoke$6(this, obj, obj2, obj3);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS633S0200000_12(Ref.BooleanRef booleanRef, Ref.BooleanRef booleanRef2, Function2<? super String, ? super Map<String, String>, Unit> function2) {
        super(3);
        this.$t = function2;
        this.l0 = booleanRef;
        this.l1 = booleanRef2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS633S0200000_12(Function2 function2, Function2<? super String, ? super Boolean, Unit> function22, C2239091Cdc c2239091Cdc) {
        super(3);
        this.$t = c2239091Cdc;
        this.l0 = function2;
        this.l1 = function22;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS633S0200000_12(FileDownloadAndScanViewModel fileDownloadAndScanViewModel, Activity activity, int i) {
        super(3);
        this.$t = i;
        this.l1 = fileDownloadAndScanViewModel;
        this.l0 = activity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS633S0200000_12(Activity activity, FileDownloadAndScanViewModel fileDownloadAndScanViewModel, int i) {
        super(3);
        this.$t = i;
        this.l0 = activity;
        this.l1 = fileDownloadAndScanViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS633S0200000_12(CompletionBlock completionBlock, CompletionBlock<Object> completionBlock2, C0KPR c0kpr) {
        super(3);
        this.$t = c0kpr;
        this.l0 = completionBlock;
        this.l1 = completionBlock2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS633S0200000_12 aLambdaS633S0200000_12, Object obj, Object obj2, Object obj3) {
        String schema = (String) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(schema, "schema");
        ((Function2) aLambdaS633S0200000_12.l0).invoke(schema, Boolean.valueOf(zBooleanValue));
        ((C2239091Cdc) aLambdaS633S0200000_12.l1).LIZ((String) obj3, zBooleanValue);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS633S0200000_12 aLambdaS633S0200000_12, Object obj, Object obj2, Object obj3) {
        String en = (String) obj;
        Map ep = (Map) obj2;
        Intrinsics.checkNotNullParameter(en, "en");
        Intrinsics.checkNotNullParameter(ep, "ep");
        ((Ref.BooleanRef) aLambdaS633S0200000_12.l0).element = true;
        ((Function2) aLambdaS633S0200000_12.l1).invoke(en, ep);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS633S0200000_12 aLambdaS633S0200000_12, Object obj, Object obj2, Object obj3) {
        String en = (String) obj;
        Map ep = (Map) obj2;
        Intrinsics.checkNotNullParameter(en, "en");
        Intrinsics.checkNotNullParameter(ep, "ep");
        ((Ref.BooleanRef) aLambdaS633S0200000_12.l0).element = true;
        ((Function2) aLambdaS633S0200000_12.l1).invoke(en, ep);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS633S0200000_12 aLambdaS633S0200000_12, Object obj, Object obj2, Object obj3) {
        final int iIntValue = ((Number) obj).intValue();
        final String str = (String) obj2;
        final JSONObject jSONObject = (JSONObject) obj3;
        CompletionBlock completionBlock = (CompletionBlock) aLambdaS633S0200000_12.l0;
        ((C0KPR) aLambdaS633S0200000_12.l1).getClass();
        completionBlock.onSuccess(new XBaseResultModel() { // from class: X.01Zn
            @Override // com.bytedance.ies.xbridge.model.idl.XBaseModel
            public final Map<String, Object> convert() {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("data", toJSON());
                return linkedHashMap;
            }

            @Override // com.bytedance.ies.xbridge.model.idl.XBaseModel
            public final JSONObject toJSON() throws JSONException {
                JSONObject jSONObject2 = new JSONObject();
                int i = iIntValue;
                String str2 = str;
                JSONObject jSONObject3 = jSONObject;
                jSONObject2.put("state", i);
                jSONObject2.put("err_msg", str2);
                jSONObject2.put("data", jSONObject3);
                return jSONObject2;
            }
        }, "success");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS633S0200000_12 aLambdaS633S0200000_12, Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        Intrinsics.checkNotNullParameter((String[]) obj2, "<unused var>");
        Intrinsics.checkNotNullParameter((String[]) obj3, "<unused var>");
        if (!zBooleanValue) {
            C1745020vOz.LJIIIIZZ((Activity) aLambdaS633S0200000_12.l0, "无存储权限", 0, 12);
            ((FileDownloadAndScanViewModel) aLambdaS633S0200000_12.l1).f.setValue(4);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS633S0200000_12 aLambdaS633S0200000_12, Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        Intrinsics.checkNotNullParameter((List) obj2, "<unused var>");
        Intrinsics.checkNotNullParameter((List) obj3, "<unused var>");
        if (zBooleanValue) {
            ((FileDownloadAndScanViewModel) aLambdaS633S0200000_12.l1).el1();
        } else {
            C1745020vOz.LJIIIIZZ((Activity) aLambdaS633S0200000_12.l0, "无存储权限", 0, 12);
            ((FileDownloadAndScanViewModel) aLambdaS633S0200000_12.l1).f.setValue(4);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS633S0200000_12 aLambdaS633S0200000_12, Object obj, Object obj2, Object obj3) {
        Integer value;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        Intrinsics.checkNotNullParameter((List) obj2, "<unused var>");
        Intrinsics.checkNotNullParameter((List) obj3, "<unused var>");
        if (zBooleanValue) {
            FileDownloadAndScanViewModel fileDownloadAndScanViewModel = (FileDownloadAndScanViewModel) aLambdaS633S0200000_12.l1;
            Activity activity = (Activity) aLambdaS633S0200000_12.l0;
            Intrinsics.checkNotNull(activity);
            Integer value2 = fileDownloadAndScanViewModel.f.getValue();
            if ((value2 == null || value2.intValue() != 5) && ((value = fileDownloadAndScanViewModel.f.getValue()) == null || value.intValue() != 6)) {
                C1745020vOz.LJIIIIZZ(activity, "请在文件下载完成后重试", 0, 12);
            } else {
                try {
                    File fileYk1 = fileDownloadAndScanViewModel.Yk1();
                    String fileName = fileDownloadAndScanViewModel.a.getFileName();
                    if (fileName.length() == 0) {
                        fileName = fileYk1.getName();
                    }
                    Intrinsics.checkNotNull(fileName);
                    if (StringsKt__StringsKt.indexOf$default((CharSequence) fileName, ".", 0, false, 6, (Object) null) <= 0) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(fileName);
                        sb.append('.');
                        sb.append(fileDownloadAndScanViewModel.a.getFileType());
                        fileName = StringBuilderCache.release(sb);
                    }
                    if (Build.VERSION.SDK_INT < 29) {
                        AhaUtil.Companion.getClass();
                        File externalStoragePublicDirectory = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(activity.getString(R.string.app_name));
                        sb2.append("/document/");
                        sb2.append(fileName);
                        File fileLIZIZ = C2376081Ht5.LIZIZ(new File(externalStoragePublicDirectory, StringBuilderCache.release(sb2)));
                        C2376081Ht5.LIZ(fileYk1, fileLIZIZ);
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("保存成功，路径为");
                        sb3.append(fileLIZIZ.getPath());
                        C1745020vOz.LJIIIIZZ(activity, StringBuilderCache.release(sb3), 0, 12);
                    } else {
                        String strLIZLLL = C2376081Ht5.LIZLLL(activity, C2376081Ht5.LJ(new FileInputStream(fileYk1), fileName, activity));
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("保存成功，路径为");
                        sb4.append(Environment.DIRECTORY_DOWNLOADS);
                        sb4.append(' ');
                        sb4.append(activity.getString(R.string.app_name));
                        sb4.append("/document/");
                        sb4.append(strLIZLLL);
                        C1745020vOz.LJIIIIZZ(activity, StringBuilderCache.release(sb4), 0, 12);
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.fil45.fil46", "safitlocinn", "java/lang/Throwable", ProfileManager.VERSION);
                    C559630LqQ.LJI(th, false, false, 14);
                    C1745020vOz.LJIIIIZZ(activity, "保存失败", 0, 12);
                }
            }
        } else {
            C1745020vOz.LJIIIIZZ((Activity) aLambdaS633S0200000_12.l0, "无存储权限", 0, 12);
        }
        return Unit.INSTANCE;
    }
}
