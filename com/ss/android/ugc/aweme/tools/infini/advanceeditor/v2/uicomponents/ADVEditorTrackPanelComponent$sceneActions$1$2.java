package com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.uicomponents;

import X.C0SI7;
import X.C0SU7;
import X.C1AOH;
import X.C2268221DjV;
import X.C711600Rox;
import X.C722920SHf;
import X.InterfaceC724950SPa;
import X.InterfaceC744940T3x;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.adveditor.ADVEditorSupportSoundEffect;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.davinci.mob.AdvancedEditMobHelperKt;
import com.ss.android.ugc.aweme.music.model.AVChooseMusicRequest;
import com.ss.android.ugc.aweme.shortvideo.infini.EditMode;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.BottomBarMenu;
import com.ss.ugc.android.editor.core.NLEEditorContext;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS68S0201000_17;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public /* synthetic */ class ADVEditorTrackPanelComponent$sceneActions$1$2 extends FunctionReferenceImpl implements Function1<View, Unit> {
    public ADVEditorTrackPanelComponent$sceneActions$1$2(Object obj) {
        super(1, obj, ADVEditorTrackPanelComponent.class, "onClickNullAudioTrack", "onClickNullAudioTrack(Landroid/view/View;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(View view) {
        invoke2(view);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(View p0) {
        Object value;
        MutableLiveData mutableLiveDataTN;
        Intrinsics.checkNotNullParameter(p0, "p0");
        ADVEditorTrackPanelComponent aDVEditorTrackPanelComponent = (ADVEditorTrackPanelComponent) this.receiver;
        NLEEditorContext nLEEditorContextF40 = aDVEditorTrackPanelComponent.I0().f40();
        InterfaceC744940T3x editModel = aDVEditorTrackPanelComponent.I0().getEditModel();
        if (!NoDoubleClickUtils.isDoubleClick(p0)) {
            if (editModel != null) {
                AdvancedEditMobHelperKt.LIZ(editModel, C711600Rox.LIZ(nLEEditorContextF40));
            }
            NLEEditorContext nLEEditorContextF402 = aDVEditorTrackPanelComponent.I0().f40();
            InterfaceC744940T3x editModel2 = aDVEditorTrackPanelComponent.I0().getEditModel();
            int iLIZIZ = ((int) (nLEEditorContextF402.getMainTrack().LJJLIIJ().get(nLEEditorContextF402.getMainTrack().LJJLIIIJLLLLLLLZ().size() - 1).LIZIZ() - (C722920SHf.LJIIIIZZ(nLEEditorContextF402) * 1000))) / 1000;
            if (iLIZIZ >= 500) {
                if (aDVEditorTrackPanelComponent.D0().lm0()) {
                    ((C0SI7) aDVEditorTrackPanelComponent.g.getValue(aDVEditorTrackPanelComponent, ADVEditorTrackPanelComponent.D[5])).show();
                    if (ADVEditorSupportSoundEffect.LIZ()) {
                        InterfaceC724950SPa interfaceC724950SPaE0 = aDVEditorTrackPanelComponent.E0();
                        if (interfaceC724950SPaE0 != null && (mutableLiveDataTN = interfaceC724950SPaE0.tN()) != null) {
                            value = mutableLiveDataTN.getValue();
                        } else {
                            value = null;
                        }
                        if (value == BottomBarMenu.DEFAULT) {
                            InterfaceC724950SPa interfaceC724950SPaE02 = aDVEditorTrackPanelComponent.E0();
                            if (interfaceC724950SPaE02 != null) {
                                interfaceC724950SPaE02.Pr(BottomBarMenu.MUSIC, null);
                            }
                            aDVEditorTrackPanelComponent.oh1(EditMode.MUSIC_SPLIT);
                            return;
                        }
                        return;
                    }
                    return;
                }
                C1AOH c1aohLJLJLLL = C2268221DjV.LIZ().LJLJLLL();
                FragmentActivity fragmentActivity = (FragmentActivity) aDVEditorTrackPanelComponent.e.getValue(aDVEditorTrackPanelComponent, ADVEditorTrackPanelComponent.D[3]);
                AVChooseMusicRequest aVChooseMusicRequest = new AVChooseMusicRequest();
                aVChooseMusicRequest.LJJJLL(iLIZIZ);
                aVChooseMusicRequest.LJLJL(iLIZIZ);
                aVChooseMusicRequest.LJJJJI(false);
                String string = C2268221DjV.LIZIZ().getString(R.string.__res_0x7f11138f);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                aVChooseMusicRequest.LJLJJLL(string);
                aVChooseMusicRequest.LJJJJLI(C2268221DjV.LIZIZ().getString(R.string.__res_0x7f11079a));
                c1aohLJLJLLL.LJJIFFI(fragmentActivity, aVChooseMusicRequest, new ALambdaS68S0201000_17(nLEEditorContextF402, iLIZIZ, editModel2, 4), null);
                return;
            }
            String string2 = ((Context) aDVEditorTrackPanelComponent.e.getValue(aDVEditorTrackPanelComponent, ADVEditorTrackPanelComponent.D[3])).getString(R.string.__res_0x7f11031f);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            C0SU7.LIZJ(string2);
        }
    }
}
