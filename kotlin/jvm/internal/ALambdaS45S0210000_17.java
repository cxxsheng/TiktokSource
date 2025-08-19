package kotlin.jvm.internal;

import X.C1387700m6f;
import X.C1DRD;
import X.C2260271DSc;
import X.InterfaceC1386740m57;
import X.InterfaceC744940T3x;
import Y.ACListenerS544S0100000_17;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.davinci.mob.AdvancedEditMobHelperKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.memories.data.MemoriesDataCenter;
import com.ss.android.ugc.aweme.memories.ui.list.MemoriesListScene;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.ILocalMemoryHelper;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.MemoryType;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.Memento;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.MementoExtKt;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditOriginTextModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory;
import com.ss.android.ugc.aweme.view.DuxMultiStylePrompt;
import com.ss.android.ugc.aweme.view.DuxPopoverPrompt;
import com.ss.android.ugc.gamora.editor.text.TextTopScene;
import com.ss.android.ugc.gamora.editor.text.toolbar.KeyBoardToolbarState;
import com.ss.android.ugc.gamora.editor.text.toolbar.KeyBoardToolbarViewModel;
import com.ss.ugc.aweme.creative.SaveLocalModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS27S0010000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes10.dex */
public class ALambdaS45S0210000_17 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public boolean z2;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS45S0210000_17 aLambdaS45S0210000_17, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLJJIJIIJIL = AdvancedEditMobHelperKt.LJJIJIIJIL((InterfaceC744940T3x) aLambdaS45S0210000_17.l1);
        if (aLambdaS45S0210000_17.z2) {
            str = "off";
        } else {
            str = "on";
        }
        eventMapBuilderLJJIJIIJIL.appendParam("to_status", str);
        eventMapBuilderLJJIJIIJIL.appendParam((Map<? extends String, ? extends String>) aLambdaS45S0210000_17.l0);
        creativeMobEvent.appendParam(eventMapBuilderLJJIJIIJIL.builder());
        creativeMobEvent.appendParam("enter_from", "clip_edit_page");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS45S0210000_17 aLambdaS45S0210000_17, Object obj) {
        Boolean bool = (Boolean) obj;
        SaveLocalModel saveLocalModel = ((VideoPublishEditModel) aLambdaS45S0210000_17.l0).getSaveLocalModel();
        Intrinsics.checkNotNull(bool);
        saveLocalModel.setSaveDraftPreCheckFail(bool.booleanValue());
        TextTopScene textTopScene = (TextTopScene) aLambdaS45S0210000_17.l1;
        boolean z = aLambdaS45S0210000_17.z2;
        VideoPublishEditModel videoPublishEditModel = (VideoPublishEditModel) aLambdaS45S0210000_17.l0;
        Intrinsics.checkNotNull(videoPublishEditModel);
        textTopScene.LLLILZJ(videoPublishEditModel, z);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS45S0210000_17 aLambdaS45S0210000_17, Object obj) {
        ((VideoPublishEditModel) aLambdaS45S0210000_17.l0).getSaveLocalModel().setSaveDraftPreCheckFail(true);
        TextTopScene textTopScene = (TextTopScene) aLambdaS45S0210000_17.l1;
        boolean z = aLambdaS45S0210000_17.z2;
        VideoPublishEditModel videoPublishEditModel = (VideoPublishEditModel) aLambdaS45S0210000_17.l0;
        Intrinsics.checkNotNull(videoPublishEditModel);
        textTopScene.LLLILZJ(videoPublishEditModel, z);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS45S0210000_17 aLambdaS45S0210000_17, Object obj) throws Resources.NotFoundException {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        DuxMultiStylePrompt duxMultiStylePrompt = (DuxMultiStylePrompt) ((Ref.ObjectRef) aLambdaS45S0210000_17.l0).element;
        if (duxMultiStylePrompt != null) {
            duxMultiStylePrompt.LIZJ();
        }
        if (aLambdaS45S0210000_17.z2) {
            MemoriesListScene memoriesListScene = (MemoriesListScene) aLambdaS45S0210000_17.l1;
            memoriesListScene.getClass();
            IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).memoriesService().localMemoryHelper().ensureLocalMemoryCanShow(memoriesListScene.getActivity(), "inside_flashback", memoriesListScene.LLJZIJLIL().getPlayerConfig(), new ALambdaS966S0100000_29(memoriesListScene, 21));
        } else {
            CreativeMonitorExperiment.LJII("flashback_local_album_close", AFLambdaS373S0000000_17.get$arr$(16));
            FragmentActivity activity = ((MemoriesListScene) aLambdaS45S0210000_17.l1).getActivity();
            final MemoriesListScene memoriesListScene2 = (MemoriesListScene) aLambdaS45S0210000_17.l1;
            Function0<Unit> function0 = new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.memories.ui.list.MemoriesListScene$showPopWindow$1$2
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    int iIndexOf;
                    MemoriesListScene memoriesListScene3 = memoriesListScene2;
                    memoriesListScene3.getClass();
                    IExternalService.Companion companion = IExternalService.Companion;
                    IExternalService.Companion.getOrDefault$default(companion, null, 1, null).memoriesService().dataService().removeMemoryTypes(CollectionsKt__CollectionsJVMKt.listOf(MemoryType.LOCAL));
                    int iIndexOf2 = 0;
                    IExternalService.Companion.getOrDefault$default(companion, null, 1, null).memoriesService().localMemoryHelper().setLocalMemoryAuthority(false);
                    ILocalMemoryHelper.DefaultImpls.setUserLocalMemoryAuthority$default(IExternalService.Companion.getOrDefault$default(companion, null, 1, null).memoriesService().localMemoryHelper(), false, null, 2, null);
                    List<Aweme> list = MemoriesDataCenter.LIZ;
                    Iterator it2 = MemoriesDataCenter.LIZLLL(memoriesListScene3.B).iterator();
                    int i = 0;
                    while (true) {
                        if (it2.hasNext()) {
                            if (!MementoExtKt.isAweme((Memento) it2.next())) {
                                break;
                            }
                            i++;
                        } else {
                            i = -1;
                            break;
                        }
                    }
                    List listLIZLLL = MemoriesDataCenter.LIZLLL(null);
                    ArrayList arrayList = new ArrayList();
                    for (Object obj2 : listLIZLLL) {
                        if (!MementoExtKt.isAweme((Memento) obj2)) {
                            arrayList.add(obj2);
                        }
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("removeDat fromPosition = ");
                    sb.append(i);
                    sb.append("  toPosition = ");
                    sb.append(arrayList.size() + i);
                    C1387700m6f.LIZ(StringBuilderCache.release(sb));
                    if (i >= 0) {
                        memoriesListScene3.LLJJJ().LLLLLLL(i, memoriesListScene3.LLJJJ().getItemCount() - i);
                    }
                    if (!arrayList.isEmpty()) {
                        List<Aweme> list2 = MemoriesDataCenter.LIZ;
                        if (!arrayList.isEmpty()) {
                            if (!arrayList.isEmpty()) {
                                iIndexOf2 = ((ArrayList) MemoriesDataCenter.LIZIZ).indexOf(CollectionsKt___CollectionsKt.first((List) arrayList));
                                iIndexOf = CollectionsKt___CollectionsKt.indexOf((List<? extends Aweme>) MemoriesDataCenter.LIZ, ((Memento) CollectionsKt___CollectionsKt.first((List) arrayList)).getPlayerAweme());
                            } else {
                                iIndexOf = 0;
                            }
                            Iterator it3 = arrayList.iterator();
                            while (it3.hasNext()) {
                                Memento memento = (Memento) it3.next();
                                if (memento.getPlayerAweme() != null) {
                                    List<Aweme> list3 = MemoriesDataCenter.LIZ;
                                    Aweme playerAweme = memento.getPlayerAweme();
                                    Intrinsics.checkNotNull(playerAweme);
                                    ((ArrayList) list3).remove(playerAweme);
                                }
                            }
                            ((ArrayList) MemoriesDataCenter.LIZIZ).removeAll(arrayList);
                            Iterator<InterfaceC1386740m57> it4 = MemoriesDataCenter.LJI.iterator();
                            while (it4.hasNext()) {
                                InterfaceC1386740m57 next = it4.next();
                                next.LJJLIIIJJIZ(iIndexOf2, arrayList.size());
                                next.LLZIL(iIndexOf, arrayList.size());
                            }
                        }
                    }
                    return Unit.INSTANCE;
                }
            };
            Intrinsics.checkNotNullParameter(activity, "<this>");
            String string = activity.getResources().getString(R.string.__res_0x7f1157a2);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            C1DRD c1drd = new C1DRD();
            C2260271DSc c2260271DSc = c1drd.LIZ;
            c2260271DSc.LJIILL = true;
            c2260271DSc.LIZIZ = string;
            c1drd.LIZIZ(activity.getString(R.string.__res_0x7f1157a4), new ACListenerS544S0100000_17(function0, 2));
            c1drd.LIZ(activity.getString(R.string.__res_0x7f1157a3), new DialogInterface.OnClickListener() { // from class: X.0S0Q
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    CreativeMonitorExperiment.LJII("flashback_local_album_close_check", new ALambdaS27S0010000_17(false, 2));
                }
            });
            CreativeStyleDialogFactory.LIZ(activity, 1012, c1drd).show();
            CreativeMonitorExperiment.LJII("flashback_local_album_close_check", AFLambdaS373S0000000_17.get$arr$(15));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS45S0210000_17 aLambdaS45S0210000_17, Object obj) {
        String str;
        String str2;
        List<String> mobHashtagList;
        List<String> mobHashtagList2;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("shoot_enter_from", ((KeyBoardToolbarViewModel) aLambdaS45S0210000_17.l1).Zk1().getEditReportModel().getEnterFrom());
        EditOriginTextModel originTextModel = ((KeyBoardToolbarViewModel) aLambdaS45S0210000_17.l1).Zk1().getOriginTextModel();
        if (originTextModel != null && (mobHashtagList = originTextModel.getMobHashtagList()) != null && (!mobHashtagList.isEmpty())) {
            EditOriginTextModel originTextModel2 = ((KeyBoardToolbarViewModel) aLambdaS45S0210000_17.l1).Zk1().getOriginTextModel();
            if (originTextModel2 != null && (mobHashtagList2 = originTextModel2.getMobHashtagList()) != null) {
                str = mobHashtagList2.get(0);
            } else {
                str = null;
            }
        } else {
            str = "";
        }
        creativeMobEvent.appendParam("trending_detail_page_trending_topic", str);
        boolean showInProfile = ((KeyBoardToolbarState) aLambdaS45S0210000_17.l0).getShowInProfile();
        String str3 = ProfileManager.VERSION;
        if (!showInProfile) {
            str2 = "0";
        } else {
            str2 = ProfileManager.VERSION;
        }
        creativeMobEvent.appendParam("from_type", str2);
        if (!aLambdaS45S0210000_17.z2) {
            str3 = "0";
        }
        creativeMobEvent.appendParam("to_type", str3);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS45S0210000_17(InterfaceC744940T3x interfaceC744940T3x, InterfaceC744940T3x interfaceC744940T3x2, boolean z, Map<String, String> map) {
        super(1);
        this.$t = map;
        this.l1 = interfaceC744940T3x;
        this.z2 = interfaceC744940T3x2;
        this.l0 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS45S0210000_17(VideoPublishEditModel videoPublishEditModel, TextTopScene textTopScene, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = videoPublishEditModel;
        this.l1 = textTopScene;
        this.z2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS45S0210000_17(KeyBoardToolbarViewModel keyBoardToolbarViewModel, KeyBoardToolbarState keyBoardToolbarState, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l1 = keyBoardToolbarViewModel;
        this.l0 = keyBoardToolbarState;
        this.z2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS45S0210000_17(Ref.ObjectRef objectRef, Ref.ObjectRef<DuxPopoverPrompt> objectRef2, boolean z, MemoriesListScene memoriesListScene) {
        super(1);
        this.$t = memoriesListScene;
        this.l0 = objectRef;
        this.z2 = objectRef2;
        this.l1 = z;
    }
}
