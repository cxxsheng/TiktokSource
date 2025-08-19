package kotlin.jvm.internal;

import X.C0UCT;
import X.C1886490z5A;
import X.C2268221DjV;
import X.C772670UCo;
import X.InterfaceC1373650lk0;
import X.InterfaceC1886640z5P;
import com.bytedance.android.ec.core.imagex.opt.ECImageMultiSizeReuseOpt;
import com.bytedance.creationkit.jni.NPError;
import com.bytedance.creationkit.jni.NPGenericTemplatePresetProcessCallback;
import com.bytedance.creationkit.jni.NPPreset;
import com.bytedance.creationkit.jni.ResourcePriorityStrategy;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.logic.AlbumAutoFilmPreload;
import com.ss.android.ugc.gamora.editor.effectsticker.utils.AppGenericTemplateService;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes32.dex */
public class ALambdaS10S1102000_37 extends Lambda implements Function0 {
    public final int $t;
    public int i2;
    public int i3;
    public Object l1;
    public String s0;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS10S1102000_37 aLambdaS10S1102000_37) {
        ECImageMultiSizeReuseOpt.InnerLruCache innerLruCacheLJ;
        if (aLambdaS10S1102000_37.i3 > 0 && aLambdaS10S1102000_37.i2 > 0) {
            ECImageMultiSizeReuseOpt eCImageMultiSizeReuseOpt = ECImageMultiSizeReuseOpt.LIZ;
            InterfaceC1886640z5P interfaceC1886640z5P = (InterfaceC1886640z5P) aLambdaS10S1102000_37.l1;
            eCImageMultiSizeReuseOpt.getClass();
            String imageUri = interfaceC1886640z5P.getImageUri();
            if (imageUri != null && (innerLruCacheLJ = eCImageMultiSizeReuseOpt.LJ()) != null) {
                innerLruCacheLJ.putCache(imageUri, C1886490z5A.LIZ(aLambdaS10S1102000_37.i3, aLambdaS10S1102000_37.i2, (InterfaceC1886640z5P) aLambdaS10S1102000_37.l1, aLambdaS10S1102000_37.s0));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS10S1102000_37 aLambdaS10S1102000_37) {
        List<InterfaceC1373650lk0> list;
        final InterfaceC1373650lk0 interfaceC1373650lk0;
        final int i = aLambdaS10S1102000_37.i3;
        if (i <= aLambdaS10S1102000_37.i2) {
            while (true) {
                AlbumAutoFilmPreload albumAutoFilmPreload = (AlbumAutoFilmPreload) aLambdaS10S1102000_37.l1;
                if (!albumAutoFilmPreload.LIZLLL) {
                    C772670UCo c772670UCo = albumAutoFilmPreload.LIZJ;
                    if (c772670UCo != null && (list = c772670UCo.LIZ) != null && (interfaceC1373650lk0 = (InterfaceC1373650lk0) CollectionsKt___CollectionsKt.getOrNull(list, i)) != null) {
                        final AlbumAutoFilmPreload albumAutoFilmPreload2 = (AlbumAutoFilmPreload) aLambdaS10S1102000_37.l1;
                        final String str = aLambdaS10S1102000_37.s0;
                        if (interfaceC1373650lk0 instanceof C0UCT) {
                            C0UCT c0uct = (C0UCT) interfaceC1373650lk0;
                            GenericTemplate genericTemplate = new GenericTemplate(c0uct.LIZ);
                            albumAutoFilmPreload2.getClass();
                            C2268221DjV.LIZ().LJJJLZIJ();
                            AppGenericTemplateService appGenericTemplateService = AppGenericTemplateService.LIZ;
                            if (appGenericTemplateService.isGenericTemplateReady(genericTemplate)) {
                                ToolsLogBusiness.GenericTemplatePerfOpt genericTemplatePerfOpt = ToolsLogBusiness.GenericTemplatePerfOpt.INSTANCE;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append(albumAutoFilmPreload2.LIZIZ);
                                sb.append(" Preload, ");
                                sb.append(str);
                                sb.append(", hit cache ");
                                sb.append(i);
                                sb.append(", ");
                                sb.append(c0uct.getName());
                                sb.append(' ');
                                sb.append(c0uct.getId());
                                ToolsLogUtil.i(genericTemplatePerfOpt, StringBuilderCache.release(sb));
                                albumAutoFilmPreload2.LIZ(0, c0uct.LIZ, 0L, "");
                            } else {
                                ToolsLogBusiness.GenericTemplatePerfOpt genericTemplatePerfOpt2 = ToolsLogBusiness.GenericTemplatePerfOpt.INSTANCE;
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append(albumAutoFilmPreload2.LIZIZ);
                                sb2.append(" Preload， ");
                                sb2.append(str);
                                sb2.append(",  begin preload ");
                                sb2.append(i);
                                sb2.append(", ");
                                sb2.append(c0uct.getName());
                                sb2.append(' ');
                                sb2.append(c0uct.getId());
                                ToolsLogUtil.i(genericTemplatePerfOpt2, StringBuilderCache.release(sb2));
                                final long jCurrentTimeMillis = System.currentTimeMillis();
                                C2268221DjV.LIZ().LJJJLZIJ();
                                appGenericTemplateService.LJIIIIZZ(genericTemplate, ResourcePriorityStrategy.InsertFrontOnly, new NPGenericTemplatePresetProcessCallback() { // from class: X.0yol
                                    @Override // com.bytedance.creationkit.jni.NPGenericTemplatePresetProcessCallback
                                    public final void onFailure(NPError nPError) {
                                        String msg;
                                        super.onFailure(nPError);
                                        ToolsLogBusiness.GenericTemplatePerfOpt genericTemplatePerfOpt3 = ToolsLogBusiness.GenericTemplatePerfOpt.INSTANCE;
                                        StringBuilder sb3 = StringBuilderCache.get();
                                        sb3.append(albumAutoFilmPreload2.LIZIZ);
                                        sb3.append(" Preload, ");
                                        sb3.append(str);
                                        sb3.append(", fail ");
                                        sb3.append(i);
                                        sb3.append(", ");
                                        sb3.append(((C0UCT) interfaceC1373650lk0).getName());
                                        sb3.append(' ');
                                        sb3.append(((C0UCT) interfaceC1373650lk0).getId());
                                        ToolsLogUtil.i(genericTemplatePerfOpt3, StringBuilderCache.release(sb3));
                                        AlbumAutoFilmPreload albumAutoFilmPreload3 = albumAutoFilmPreload2;
                                        CKGenericTemplateModel cKGenericTemplateModel = ((C0UCT) interfaceC1373650lk0).LIZ;
                                        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                                        StringBuilder sb4 = StringBuilderCache.get();
                                        sb4.append("error: ");
                                        if (nPError != null) {
                                            msg = nPError.getMsg();
                                        } else {
                                            msg = null;
                                        }
                                        sb4.append(msg);
                                        albumAutoFilmPreload3.LIZ(2, cKGenericTemplateModel, jCurrentTimeMillis2, StringBuilderCache.release(sb4));
                                    }

                                    @Override // com.bytedance.creationkit.jni.NPGenericTemplatePresetProcessCallback
                                    public final void onSuccess(NPPreset nPPreset) {
                                        super.onSuccess(nPPreset);
                                        ToolsLogBusiness.GenericTemplatePerfOpt genericTemplatePerfOpt3 = ToolsLogBusiness.GenericTemplatePerfOpt.INSTANCE;
                                        StringBuilder sb3 = StringBuilderCache.get();
                                        sb3.append(albumAutoFilmPreload2.LIZIZ);
                                        sb3.append(" Preload, ");
                                        sb3.append(str);
                                        sb3.append(", success ");
                                        sb3.append(i);
                                        sb3.append(", ");
                                        sb3.append(((C0UCT) interfaceC1373650lk0).getName());
                                        sb3.append(' ');
                                        sb3.append(((C0UCT) interfaceC1373650lk0).getId());
                                        ToolsLogUtil.i(genericTemplatePerfOpt3, StringBuilderCache.release(sb3));
                                        albumAutoFilmPreload2.LIZ(1, ((C0UCT) interfaceC1373650lk0).LIZ, System.currentTimeMillis() - jCurrentTimeMillis, "");
                                    }
                                });
                            }
                        }
                    }
                    if (i == aLambdaS10S1102000_37.i2) {
                        break;
                    }
                    i++;
                } else {
                    break;
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS10S1102000_37(int i, int i2, InterfaceC1886640z5P interfaceC1886640z5P, String str, int i3) {
        super(0);
        this.$t = i3;
        this.i3 = i;
        this.i2 = i2;
        this.l1 = interfaceC1886640z5P;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS10S1102000_37(int i, int i2, AlbumAutoFilmPreload albumAutoFilmPreload, String str, int i3) {
        super(0);
        this.$t = i3;
        this.i3 = i;
        this.i2 = i2;
        this.l1 = albumAutoFilmPreload;
        this.s0 = str;
    }
}
