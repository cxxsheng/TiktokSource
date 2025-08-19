package kotlin.jvm.internal;

import X.C418520GMl;
import X.InterfaceC1375510ln0;
import android.app.Activity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.editSticker.model.StickerMobParams;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.CustomSticker;
import com.ss.android.ugc.aweme.tools.infini.sticker.panel.InfiniStickerPanelScene;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.gamora.editor.sticker.panel.EditStickerPanelScene;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes24.dex */
public class ALambdaS96S1300000_29 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS96S1300000_29 aLambdaS96S1300000_29) {
        InfiniStickerPanelScene infiniStickerPanelScene = (InfiniStickerPanelScene) aLambdaS96S1300000_29.l3;
        InterfaceC1375510ln0 interfaceC1375510ln0 = infiniStickerPanelScene.h;
        if (interfaceC1375510ln0 != null) {
            Activity activity = infiniStickerPanelScene.getActivity();
            if (activity == null) {
                activity = ActivityStack.getTopActivity();
            }
            interfaceC1375510ln0.l2(activity, (CustomSticker) aLambdaS96S1300000_29.l1, aLambdaS96S1300000_29.s0, (StickerMobParams) aLambdaS96S1300000_29.l2);
        }
        InfiniStickerPanelScene.LLJZIJLIL((InfiniStickerPanelScene) aLambdaS96S1300000_29.l3, true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS96S1300000_29 aLambdaS96S1300000_29) {
        try {
            EditStickerPanelScene editStickerPanelScene = (EditStickerPanelScene) aLambdaS96S1300000_29.l3;
            InterfaceC1375510ln0 interfaceC1375510ln0 = editStickerPanelScene.f;
            if (interfaceC1375510ln0 != null) {
                Activity activity = editStickerPanelScene.getActivity();
                if (activity == null) {
                    activity = ActivityStack.getTopActivity();
                }
                interfaceC1375510ln0.l2(activity, (CustomSticker) aLambdaS96S1300000_29.l1, aLambdaS96S1300000_29.s0, (StickerMobParams) aLambdaS96S1300000_29.l2);
            }
            EditStickerPanelScene.LLLFF((EditStickerPanelScene) aLambdaS96S1300000_29.l3, true);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.st.pa.EditStickerPanelScene$stickerClickListener$1$onCustomStickerClick$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            C418520GMl c418520GMl = C418520GMl.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onCustomStickerClick: ");
            sb.append(ActivityStack.getTopActivity().getLocalClassName());
            sb.append(", ");
            sb.append(e.getMessage());
            ToolsLogUtil.e(c418520GMl, StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS96S1300000_29(EditStickerPanelScene editStickerPanelScene, CustomSticker customSticker, String str, StickerMobParams stickerMobParams, int i) {
        super(0);
        this.$t = i;
        this.l3 = editStickerPanelScene;
        this.l1 = customSticker;
        this.s0 = str;
        this.l2 = stickerMobParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS96S1300000_29(InfiniStickerPanelScene infiniStickerPanelScene, CustomSticker customSticker, String str, StickerMobParams stickerMobParams, int i) {
        super(0);
        this.$t = i;
        this.l3 = infiniStickerPanelScene;
        this.l1 = customSticker;
        this.s0 = str;
        this.l2 = stickerMobParams;
    }
}
