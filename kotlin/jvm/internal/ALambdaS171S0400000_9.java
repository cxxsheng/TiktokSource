package kotlin.jvm.internal;

import X.C0G6C;
import X.C0G6E;
import X.C0G6J;
import X.C0G6K;
import X.C0G6O;
import X.C0G77;
import X.C0GDR;
import X.C0GU1;
import X.C1DRD;
import X.C207800kL;
import X.C429090GlM;
import X.C430550Gni;
import X.InterfaceC413960G4x;
import X.InterfaceC414560G7f;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.effect.SlideEffectDowngradeCategory;
import com.ss.android.ugc.aweme.services.composer.IComposerService;
import com.ss.android.ugc.aweme.services.composer.common.Callback;
import com.ss.android.ugc.aweme.services.composer.edit.EditComposerCompat;
import com.ss.android.ugc.aweme.services.composer.publish.PublishComposerCompat;
import com.ss.android.ugc.aweme.setting.CategoryEffectFetchByPageExperiment;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.cocreate.creatoredit.CoCreatorRoleSelectPanelV2;
import com.ss.android.ugc.aweme.shortvideo.cocreate.model.CoCreatorRoleStruct;
import com.ss.android.ugc.aweme.shortvideo.cocreate.search.CoCreateUserPanelV2;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.sticker.model.PropInfoData;
import com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.RedPacketRestoreHandler;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel;
import com.ss.android.ugc.gamora.recorder.sticker.page.CategoryEffectPageSource;
import io.reactivex.SingleEmitter;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.ALambdaS171S0400000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public class ALambdaS171S0400000_9 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            case 4:
                return invoke$4(this, obj, obj2);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS171S0400000_9 aLambdaS171S0400000_9, Object obj, Object obj2) {
        IComposerService loadServiceByUser = (IComposerService) obj;
        String it = (String) obj2;
        Intrinsics.checkNotNullParameter(loadServiceByUser, "$this$loadServiceByUser");
        Intrinsics.checkNotNullParameter(it, "it");
        loadServiceByUser.startEditor((Activity) aLambdaS171S0400000_9.l0, (EditComposerCompat) aLambdaS171S0400000_9.l2, (PublishComposerCompat) aLambdaS171S0400000_9.l3, null, null, null, (Callback) aLambdaS171S0400000_9.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS171S0400000_9 aLambdaS171S0400000_9, Object obj, Object obj2) {
        C0G6K c0g6k;
        String panel = (String) obj;
        C0G6J stickerRepositoryFactory = (C0G6J) obj2;
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(stickerRepositoryFactory, "stickerRepositoryFactory");
        if (((ObjectContainer) aLambdaS171S0400000_9.l2) != null && (stickerRepositoryFactory instanceof C0G6K) && (c0g6k = (C0G6K) stickerRepositoryFactory) != null) {
            c0g6k.LJI = new ALambdaS840S0100000_9((C0G77) aLambdaS171S0400000_9.l0, 88);
            c0g6k.LJII = new ALambdaS840S0100000_9((C0G77) aLambdaS171S0400000_9.l0, 89);
            if (CategoryEffectFetchByPageExperiment.support()) {
                C0GDR c0gdr = (C0GDR) aLambdaS171S0400000_9.l3;
                if (c0gdr instanceof C0GU1) {
                    c0g6k.LJIIIZ = new ALambdaS585S0200000_9((C0G77) aLambdaS171S0400000_9.l0, c0gdr, 5);
                }
                final C0G77 c0g77 = (C0G77) aLambdaS171S0400000_9.l0;
                final List list = (List) aLambdaS171S0400000_9.l1;
                c0g6k.LJIIJ = new Function4<Lazy<? extends C0G6O>, Lazy<? extends C0G6C>, Lazy<? extends InterfaceC414560G7f>, Lazy<? extends InterfaceC413960G4x>, C0G6E>() { // from class: com.ss.android.ugc.aweme.servicimpl.FlavorHookServiceDefaultHolder$flavorService$1$createStickerDataManagerFactory$postProcessor$1$4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(4);
                    }

                    @Override // kotlin.jvm.functions.Function4
                    public /* bridge */ /* synthetic */ C0G6E invoke(Lazy<? extends C0G6O> lazy, Lazy<? extends C0G6C> lazy2, Lazy<? extends InterfaceC414560G7f> lazy3, Lazy<? extends InterfaceC413960G4x> lazy4) {
                        Lazy<? extends C0G6O> filter = lazy;
                        Lazy<? extends C0G6C> pin = lazy2;
                        Lazy<? extends InterfaceC414560G7f> categoryPreProcessor = lazy3;
                        Lazy<? extends InterfaceC413960G4x> categoryPostProcessor = lazy4;
                        Intrinsics.checkNotNullParameter(filter, "filter");
                        Intrinsics.checkNotNullParameter(pin, "pin");
                        Intrinsics.checkNotNullParameter(categoryPreProcessor, "categoryPreProcessor");
                        Intrinsics.checkNotNullParameter(categoryPostProcessor, "categoryPostProcessor");
                        C0G77 c0g772 = c0g77;
                        PropInfoData propInfoData = c0g772.LJIIIIZZ;
                        List<EffectCategoryModel> list2 = list;
                        String str = c0g772.LJFF;
                        if (str == null) {
                            str = (String) SlideEffectDowngradeCategory.LIZIZ.getValue();
                        }
                        return new CategoryEffectPageSource(propInfoData, str, list2, filter, pin, categoryPreProcessor, categoryPostProcessor, c0g77.LJIJ);
                    }
                };
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS171S0400000_9 aLambdaS171S0400000_9, Object obj, Object obj2) {
        String str = (String) obj;
        final boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        if (str != null && str.length() != 0) {
            Context context = (Context) aLambdaS171S0400000_9.l0;
            C1DRD c1drd = new C1DRD();
            Context context2 = (Context) aLambdaS171S0400000_9.l0;
            final RedPacketRestoreHandler redPacketRestoreHandler = (RedPacketRestoreHandler) aLambdaS171S0400000_9.l3;
            final AwemeDraft awemeDraft = (AwemeDraft) aLambdaS171S0400000_9.l1;
            final SingleEmitter singleEmitter = (SingleEmitter) aLambdaS171S0400000_9.l2;
            c1drd.LIZ.LIZ = str;
            c1drd.LIZIZ(context2.getString(R.string.__res_0x7f1138bc), new DialogInterface.OnClickListener() { // from class: X.0GPP
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    ALambdaS171S0400000_9.invoke$mayUpdateBeforeContinue$0(zBooleanValue, redPacketRestoreHandler, awemeDraft, singleEmitter);
                }
            });
            CreativeStyleDialogFactory.LIZ(context, 1502, c1drd).show();
        } else {
            invoke$mayUpdateBeforeContinue$0(zBooleanValue, (RedPacketRestoreHandler) aLambdaS171S0400000_9.l3, (AwemeDraft) aLambdaS171S0400000_9.l1, (SingleEmitter) aLambdaS171S0400000_9.l2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS171S0400000_9 aLambdaS171S0400000_9, Object obj, Object obj2) throws Resources.NotFoundException {
        String string;
        Resources resources;
        CoCreatorRoleStruct coCreatorRoleStruct;
        CoCreatorRoleSelectPanelV2 panel = (CoCreatorRoleSelectPanelV2) obj;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(panel, "panel");
        int iLIZIZ = -1;
        if (iIntValue == -1) {
            panel.dismiss();
        } else {
            List<CoCreatorRoleStruct> roleList = ((CoCreateUserPanelV2) aLambdaS171S0400000_9.l3).getRoleList();
            if (roleList != null && (coCreatorRoleStruct = roleList.get(iIntValue)) != null) {
                iLIZIZ = coCreatorRoleStruct.LIZIZ();
            }
            C430550Gni c430550Gni = (C430550Gni) aLambdaS171S0400000_9.l2;
            List<CoCreatorRoleStruct> roleList2 = ((CoCreateUserPanelV2) aLambdaS171S0400000_9.l3).getRoleList();
            Intrinsics.checkNotNull(roleList2);
            if (c430550Gni.bl1(iLIZIZ, roleList2) > 0) {
                ((Function1) aLambdaS171S0400000_9.l1).invoke(Integer.valueOf(iLIZIZ));
                panel.dismiss();
            } else {
                C430550Gni c430550Gni2 = (C430550Gni) aLambdaS171S0400000_9.l2;
                List<CoCreatorRoleStruct> roleList3 = ((CoCreateUserPanelV2) aLambdaS171S0400000_9.l3).getRoleList();
                Intrinsics.checkNotNull(roleList3);
                c430550Gni2.getClass();
                int iAl1 = C430550Gni.al1(iLIZIZ, roleList3);
                FragmentActivity fragmentActivity = (FragmentActivity) aLambdaS171S0400000_9.l0;
                Context context = ((CoCreateUserPanelV2) aLambdaS171S0400000_9.l3).getContext();
                if (context != null && (resources = context.getResources()) != null) {
                    string = resources.getString(R.string.__res_0x7f118ca8, String.valueOf(iAl1));
                } else {
                    string = null;
                }
                CreativeStyleToastFactory.LIZLLL(fragmentActivity, string, CreativeStyleToastFactory.ToastScene.PUBLISH);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS171S0400000_9 aLambdaS171S0400000_9, Object obj, Object obj2) {
        C0G6K c0g6k;
        ShortVideoContext shortVideoContext;
        String panel = (String) obj;
        C0G6J stickerRepositoryFactory = (C0G6J) obj2;
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(stickerRepositoryFactory, "stickerRepositoryFactory");
        ObjectContainer objectContainer = (ObjectContainer) aLambdaS171S0400000_9.l2;
        if (objectContainer != null && (stickerRepositoryFactory instanceof C0G6K) && (c0g6k = (C0G6K) stickerRepositoryFactory) != null && (shortVideoContext = (ShortVideoContext) objectContainer.LJIILIIL(null, ShortVideoContext.class)) != null) {
            c0g6k.LJI = new ALambdaS534S0200000_9(shortVideoContext, (C0G77) aLambdaS171S0400000_9.l0, 28);
            c0g6k.LJII = new ALambdaS840S0100000_9((C0G77) aLambdaS171S0400000_9.l0, 216);
            if (C207800kL.LIZ()) {
                c0g6k.LJIIIIZZ = new ALambdaS138S1200000_9(panel, (C0GDR) aLambdaS171S0400000_9.l3, (ObjectContainer) aLambdaS171S0400000_9.l2, 6);
            }
            if (CategoryEffectFetchByPageExperiment.support()) {
                C0GDR c0gdr = (C0GDR) aLambdaS171S0400000_9.l3;
                if (c0gdr instanceof C0GU1) {
                    c0g6k.LJIIIZ = new ALambdaS585S0200000_9((C0G77) aLambdaS171S0400000_9.l0, c0gdr, 12);
                }
                final C0G77 c0g77 = (C0G77) aLambdaS171S0400000_9.l0;
                final List list = (List) aLambdaS171S0400000_9.l1;
                c0g6k.LJIIJ = new Function4<Lazy<? extends C0G6O>, Lazy<? extends C0G6C>, Lazy<? extends InterfaceC414560G7f>, Lazy<? extends InterfaceC413960G4x>, C0G6E>() { // from class: com.ss.android.ugc.aweme.shortvideo.dylite.serviceimpl.DyliteFlavorHookServiceImpl$createStickerDataManagerFactory$postProcessor$1$5
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(4);
                    }

                    @Override // kotlin.jvm.functions.Function4
                    public /* bridge */ /* synthetic */ C0G6E invoke(Lazy<? extends C0G6O> lazy, Lazy<? extends C0G6C> lazy2, Lazy<? extends InterfaceC414560G7f> lazy3, Lazy<? extends InterfaceC413960G4x> lazy4) {
                        Lazy<? extends C0G6O> filter = lazy;
                        Lazy<? extends C0G6C> pin = lazy2;
                        Lazy<? extends InterfaceC414560G7f> categoryPreProcessor = lazy3;
                        Lazy<? extends InterfaceC413960G4x> categoryPostProcessor = lazy4;
                        Intrinsics.checkNotNullParameter(filter, "filter");
                        Intrinsics.checkNotNullParameter(pin, "pin");
                        Intrinsics.checkNotNullParameter(categoryPreProcessor, "categoryPreProcessor");
                        Intrinsics.checkNotNullParameter(categoryPostProcessor, "categoryPostProcessor");
                        C0G77 c0g772 = c0g77;
                        return new CategoryEffectPageSource(c0g772.LJIIIIZZ, c0g772.LJFF, list, filter, pin, categoryPreProcessor, categoryPostProcessor, false);
                    }
                };
            }
        }
        return Unit.INSTANCE;
    }

    public static final void invoke$mayUpdateBeforeContinue$0(boolean z, RedPacketRestoreHandler redPacketRestoreHandler, AwemeDraft awemeDraft, SingleEmitter<C429090GlM> singleEmitter) {
        if (z) {
            redPacketRestoreHandler.LJI(awemeDraft, singleEmitter);
        } else {
            singleEmitter.onSuccess(C429090GlM.LJI);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS171S0400000_9(Activity activity, EditComposerCompat editComposerCompat, PublishComposerCompat publishComposerCompat, Callback callback, int i) {
        super(2);
        this.$t = i;
        this.l0 = activity;
        this.l2 = editComposerCompat;
        this.l3 = publishComposerCompat;
        this.l1 = callback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS171S0400000_9(ObjectContainer objectContainer, ObjectContainer objectContainer2, C0GDR c0gdr, C0G77 c0g77, List<? extends EffectCategoryModel> list) {
        super(2);
        this.$t = list;
        this.l2 = objectContainer;
        this.l3 = objectContainer2;
        this.l0 = c0gdr;
        this.l1 = c0g77;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS171S0400000_9(CoCreateUserPanelV2 coCreateUserPanelV2, CoCreateUserPanelV2 coCreateUserPanelV22, C430550Gni c430550Gni, Function1<? super Integer, Unit> function1, FragmentActivity fragmentActivity) {
        super(2);
        this.$t = fragmentActivity;
        this.l3 = coCreateUserPanelV2;
        this.l2 = coCreateUserPanelV22;
        this.l1 = c430550Gni;
        this.l0 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS171S0400000_9(Context context, Context context2, RedPacketRestoreHandler redPacketRestoreHandler, AwemeDraft awemeDraft, SingleEmitter<C429090GlM> singleEmitter) {
        super(2);
        this.$t = singleEmitter;
        this.l0 = context;
        this.l3 = context2;
        this.l1 = redPacketRestoreHandler;
        this.l2 = awemeDraft;
    }
}
