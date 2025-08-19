package kotlin.jvm.internal;

import X.C0GHI;
import X.C0R93;
import X.C0SDQ;
import X.C0TGN;
import X.C0THS;
import X.C0TIW;
import X.C0UBN;
import X.C1G59;
import X.C23533093w;
import X.C3071010w;
import X.C719870S5m;
import X.C751870TUo;
import X.C751880TUp;
import X.C754320Tbf;
import X.C771600U8l;
import android.app.Dialog;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.images.ImageEditBean;
import com.ss.android.ugc.aweme.images.ImageQualityInfo;
import com.ss.android.ugc.aweme.imgtemplate.ImageTemplateActivityResult;
import com.ss.android.ugc.aweme.property.EnableOpenImageQualityReport;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.model.PublishImageModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.tools.imagetemplate.SimpleImageTemplateComponent;
import com.ss.android.ugc.aweme.tools.imagetemplate.bean.TemplateData;
import com.ss.android.ugc.aweme.wavepublish.imagegroup.ImageGroupCompileTask;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* loaded from: classes11.dex */
public class ALambdaS4S0400100_18 extends Lambda implements Function1 {
    public final int $t;
    public long j4;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS4S0400100_18 aLambdaS4S0400100_18, Object obj) {
        C0UBN c0ubn = (C0UBN) obj;
        ((SimpleImageTemplateComponent) aLambdaS4S0400100_18.l3).f.LIZ();
        ((Dialog) aLambdaS4S0400100_18.l2).dismiss();
        ((Function1) aLambdaS4S0400100_18.l0).invoke(new ImageTemplateActivityResult.ChangeTemplate(((TemplateData) aLambdaS4S0400100_18.l1).getTemplateId(), ((TemplateData) aLambdaS4S0400100_18.l1).getMediaId(), ((SimpleImageTemplateComponent) aLambdaS4S0400100_18.l3).c.getOriginImgPath(), c0ubn.LIZ, c0ubn.LIZIZ));
        C719870S5m c719870S5m = C719870S5m.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("save ImageTemplate success, time cost = ");
        sb.append(System.currentTimeMillis() - aLambdaS4S0400100_18.j4);
        sb.append("ms");
        c719870S5m.LJIIJ(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS4S0400100_18 aLambdaS4S0400100_18, Object obj) {
        String str;
        Object next;
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jCurrentTimeMillis = System.currentTimeMillis() - aLambdaS4S0400100_18.j4;
        if (((Ref.BooleanRef) aLambdaS4S0400100_18.l1).element) {
            str = "publish_pre_compile";
        } else {
            str = "publish_compile";
        }
        C23533093w.LIZ(it.size(), jCurrentTimeMillis, str);
        C0THS c0ths = C0THS.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("all compile success cost = ");
        sb.append(jCurrentTimeMillis);
        String strRelease = StringBuilderCache.release(sb);
        c0ths.getClass();
        C0THS.LJIIL(str, strRelease);
        C0TGN c0tgn = (C0TGN) aLambdaS4S0400100_18.l3;
        VideoPublishEditModel videoPublishEditModel = (VideoPublishEditModel) aLambdaS4S0400100_18.l0;
        C0R93 c0r93 = (C0R93) aLambdaS4S0400100_18.l2;
        Iterator it2 = it.iterator();
        while (true) {
            boolean z = false;
            if (it2.hasNext()) {
                C0SDQ c0sdq = (C0SDQ) it2.next();
                if (c0sdq.LIZ.length() == 0) {
                    z = true;
                }
                if (z) {
                    C0TIW.LIZJ.LJ("CompileTask Failed By ImagePathIsEmpty");
                    ImageGroupCompileTask.LIZLLL(c0r93, -1002, "OUTPUT PATH IS EMPTY");
                    break;
                }
                if (!new File(c0sdq.LIZ).exists()) {
                    C0TIW.LIZJ.LJ("CompileTask Failed By file not exist");
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("OUTPUT PATH IS NOT EXIST：");
                    sb2.append(c0sdq.LIZ);
                    ImageGroupCompileTask.LIZLLL(c0r93, -1002, StringBuilderCache.release(sb2));
                    break;
                }
                PublishImageModel publishImageModel = new PublishImageModel("", c0sdq.LIZ, (int) c0sdq.LJFF, (int) c0sdq.LJ, c0sdq.LIZLLL);
                ((ArrayList) c0tgn.LIZ).add(publishImageModel);
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                if ((EnableOpenImageQualityReport.LIZ() || C3071010w.LIZ()) && videoPublishEditModel != null) {
                    try {
                        Map mapLIZ = C754320Tbf.LIZ(publishImageModel.getOrgPath());
                        if (mapLIZ != null && !mapLIZ.isEmpty()) {
                            Iterator<T> it3 = videoPublishEditModel.getImageAlbumData().getImageAlbumItems().iterator();
                            while (true) {
                                if (it3.hasNext()) {
                                    next = it3.next();
                                    if (Intrinsics.areEqual(((ImageEditBean) next).getEditPath(), publishImageModel.getOrgPath())) {
                                        break;
                                    }
                                } else {
                                    next = null;
                                    break;
                                }
                            }
                            ImageEditBean imageEditBean = (ImageEditBean) next;
                            if (imageEditBean != null && imageEditBean.getImageQualityInfo() == null) {
                                if (imageEditBean.getImageQualityInfo() == null) {
                                    imageEditBean.setImageQualityInfo(new ImageQualityInfo(null, null, null));
                                }
                                ImageQualityInfo imageQualityInfo = imageEditBean.getImageQualityInfo();
                                Intrinsics.checkNotNull(imageQualityInfo);
                                C754320Tbf.LIZJ(imageQualityInfo, mapLIZ, publishImageModel, imageEditBean);
                                if (C3071010w.LIZ()) {
                                    C751880TUp.LIZ(videoPublishEditModel, imageEditBean.getImageQualityInfo(), imageEditBean);
                                }
                            }
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vid11.pu.ima87", "watpubres", "java/lang/Exception", ProfileManager.VERSION);
                        C771600U8l.LIZJ.LJII(e);
                    }
                }
                C771600U8l c771600U8l = C771600U8l.LIZJ;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("watchPublishResult time: ");
                sb3.append(System.currentTimeMillis() - jCurrentTimeMillis2);
                StringBuilderCache.release(sb3);
                c771600U8l.LIZJ();
                C0TIW c0tiw = C0TIW.LIZJ;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("CompileTask Success, image: ");
                sb4.append(c0sdq.LIZ);
                c0tiw.LJIIJ(StringBuilderCache.release(sb4));
            } else {
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("compile success size:");
                sb5.append(((ArrayList) ((C0TGN) aLambdaS4S0400100_18.l3).LIZ).size());
                C751870TUo.LIZ(StringBuilderCache.release(sb5));
                if (((ArrayList) ((C0TGN) aLambdaS4S0400100_18.l3).LIZ).size() != ((VideoPublishEditModel) aLambdaS4S0400100_18.l0).getImageAlbumData().getImageAlbumItems().size()) {
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("compile result size not equal, result:");
                    sb6.append(((ArrayList) ((C0TGN) aLambdaS4S0400100_18.l3).LIZ).size());
                    sb6.append(" source:");
                    sb6.append(((VideoPublishEditModel) aLambdaS4S0400100_18.l0).getImageAlbumData().getImageAlbumItems().size());
                    String msg = StringBuilderCache.release(sb6);
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    C0GHI c0ghi = C0GHI.LIZIZ;
                    StringBuilder sb7 = StringBuilderCache.get();
                    sb7.append("ImageGroupCompileTask ");
                    sb7.append(msg);
                    C1G59.LJI(c0ghi, StringBuilderCache.release(sb7));
                    Throwable th = new Throwable();
                    StringBuilder sb8 = StringBuilderCache.get();
                    sb8.append("ImageGroupCompileTask : ");
                    sb8.append(msg);
                    String strRelease2 = StringBuilderCache.release(sb8);
                    CreativeMonitorExperiment creativeMonitorExperiment = CreativeMonitorExperiment.LIZ;
                    EnsureManager.ensureNotReachHere(th, strRelease2);
                }
                StringBuilder sb9 = StringBuilderCache.get();
                sb9.append("compile end, cost:");
                sb9.append(jCurrentTimeMillis);
                C751870TUo.LIZ(StringBuilderCache.release(sb9));
                C0TIW c0tiw2 = C0TIW.LIZJ;
                StringBuilder sb10 = StringBuilderCache.get();
                sb10.append("CompileTask Success, cost:");
                sb10.append(jCurrentTimeMillis);
                c0tiw2.LJIIJ(StringBuilderCache.release(sb10));
                ((C0R93) aLambdaS4S0400100_18.l2).LIZIZ((C0TGN) aLambdaS4S0400100_18.l3, false);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 9, insn: 0x0000: IPUT (r9 I:int), (r2 I:kotlin.jvm.internal.ALambdaS4S0400100_18) (LINE:100859904) kotlin.jvm.internal.ALambdaS4S0400100_18.$t int, block:B:2:0x0000 */
    public ALambdaS4S0400100_18(SimpleImageTemplateComponent simpleImageTemplateComponent, SimpleImageTemplateComponent simpleImageTemplateComponent2, Dialog dialog, Function1<? super ImageTemplateActivityResult.ChangeTemplate, Unit> function1, TemplateData templateData, long j) {
        int i;
        super(1);
        this.$t = i;
        this.l3 = simpleImageTemplateComponent;
        this.l2 = simpleImageTemplateComponent2;
        this.l0 = dialog;
        this.l1 = function1;
        this.j4 = templateData;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS4S0400100_18(long j, Ref.BooleanRef booleanRef, C0TGN c0tgn, VideoPublishEditModel videoPublishEditModel, C0R93 c0r93, int i) {
        super(1);
        this.$t = i;
        this.j4 = j;
        this.l1 = booleanRef;
        this.l3 = c0tgn;
        this.l0 = videoPublishEditModel;
        this.l2 = c0r93;
    }
}
