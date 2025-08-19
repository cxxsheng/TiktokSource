package kotlin.jvm.internal;

import android.view.View;
import android.widget.TextView;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.progressbar.ImagesProgressGroupView;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.uicomponents.ADVEditorPreviewComponent;
import com.ss.android.ugc.aweme.tools.infini.audioeffect.ui.InfiniAudioEffectScene;
import com.ss.android.ugc.gamora.editor.sticker.lyric.EditLyricStickerScene;
import com.ss.android.ugc.gamora.editor.utils.EditSaveLocalHelper;
import com.ss.ugc.android.editor.track.widget.EditScroller;
import com.ss.ugc.android.editor.track.widget.ItemTrackLayout;
import com.ss.ugc.android.editor.track.widget.MultiTrackLayout;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes10.dex */
public class ALambdaS162S0101000_17 extends Lambda implements Function0 {
    public final int $t;
    public int i1;
    public Object l0;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS162S0101000_17 aLambdaS162S0101000_17) {
        ((ADVEditorPreviewComponent) aLambdaS162S0101000_17.l0).x0().lq0(aLambdaS162S0101000_17.i1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS162S0101000_17 aLambdaS162S0101000_17) {
        ((EditLyricStickerScene) aLambdaS162S0101000_17.l0).LLL(aLambdaS162S0101000_17.i1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS162S0101000_17 aLambdaS162S0101000_17) {
        ((EditSaveLocalHelper) aLambdaS162S0101000_17.l0).LIZ.VF(aLambdaS162S0101000_17.i1, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS162S0101000_17 aLambdaS162S0101000_17) {
        ((EditSaveLocalHelper) aLambdaS162S0101000_17.l0).LIZ.VF(aLambdaS162S0101000_17.i1, true);
        int i = aLambdaS162S0101000_17.i1;
        if (i == 1) {
            ((EditSaveLocalHelper) aLambdaS162S0101000_17.l0).LIZ.kd0(i, true);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS162S0101000_17 aLambdaS162S0101000_17) {
        int size = View.MeasureSpec.getSize(aLambdaS162S0101000_17.i1);
        EditScroller editScroller = (EditScroller) aLambdaS162S0101000_17.l0;
        if (size == 0) {
            size = editScroller.getScreenWidth();
        }
        return Integer.valueOf(size);
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS162S0101000_17 aLambdaS162S0101000_17) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(((ImagesProgressGroupView) aLambdaS162S0101000_17.l0).getContext().getString(R.string.__res_0x7f114d9e));
        sb.append(aLambdaS162S0101000_17.i1 + 1);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS162S0101000_17 aLambdaS162S0101000_17) {
        View viewLIZ;
        if (aLambdaS162S0101000_17.i1 >= 0) {
            int size = ((ArrayList) ((MultiTrackLayout) aLambdaS162S0101000_17.l0).a).size();
            int i = aLambdaS162S0101000_17.i1;
            if (size > i && (viewLIZ = ((ItemTrackLayout) ((ArrayList) ((MultiTrackLayout) aLambdaS162S0101000_17.l0).a).get(i)).LIZ(R.id.l84)) != null) {
                viewLIZ.postInvalidate();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS162S0101000_17 aLambdaS162S0101000_17) {
        int i = aLambdaS162S0101000_17.i1;
        if (i == 10) {
            ((InfiniAudioEffectScene) aLambdaS162S0101000_17.l0).l = System.currentTimeMillis();
            InfiniAudioEffectScene infiniAudioEffectScene = (InfiniAudioEffectScene) aLambdaS162S0101000_17.l0;
            DmtStatusView dmtStatusView = infiniAudioEffectScene.f13182m;
            if (dmtStatusView != null) {
                dmtStatusView.setVisibility(0);
            }
            DmtTextView dmtTextView = infiniAudioEffectScene.n;
            if (dmtTextView != null) {
                dmtTextView.setVisibility(0);
            }
            DmtStatusView dmtStatusView2 = infiniAudioEffectScene.f13182m;
            if (dmtStatusView2 != null) {
                dmtStatusView2.showLoading();
            }
            ViewPager viewPager = ((InfiniAudioEffectScene) aLambdaS162S0101000_17.l0).e;
            if (viewPager != null) {
                viewPager.setVisibility(4);
            }
        } else if (i == 12) {
            InfiniAudioEffectScene infiniAudioEffectScene2 = (InfiniAudioEffectScene) aLambdaS162S0101000_17.l0;
            DmtTextView dmtTextView2 = infiniAudioEffectScene2.n;
            if (dmtTextView2 != null) {
                dmtTextView2.setVisibility(8);
            }
            DmtStatusView dmtStatusView3 = infiniAudioEffectScene2.f13182m;
            if (dmtStatusView3 != null) {
                dmtStatusView3.reset();
            }
            DmtStatusView dmtStatusView4 = infiniAudioEffectScene2.f13182m;
            if (dmtStatusView4 != null) {
                dmtStatusView4.setVisibility(8);
            }
            TextView textView = ((InfiniAudioEffectScene) aLambdaS162S0101000_17.l0).o;
            if (textView != null) {
                textView.setVisibility(0);
            }
            ViewPager viewPager2 = ((InfiniAudioEffectScene) aLambdaS162S0101000_17.l0).e;
            if (viewPager2 != null) {
                viewPager2.setVisibility(8);
            }
        } else if (i == 11) {
            InfiniAudioEffectScene infiniAudioEffectScene3 = (InfiniAudioEffectScene) aLambdaS162S0101000_17.l0;
            DmtTextView dmtTextView3 = infiniAudioEffectScene3.n;
            if (dmtTextView3 != null) {
                dmtTextView3.setVisibility(8);
            }
            DmtStatusView dmtStatusView5 = infiniAudioEffectScene3.f13182m;
            if (dmtStatusView5 != null) {
                dmtStatusView5.reset();
            }
            DmtStatusView dmtStatusView6 = infiniAudioEffectScene3.f13182m;
            if (dmtStatusView6 != null) {
                dmtStatusView6.setVisibility(8);
            }
            TextView textView2 = ((InfiniAudioEffectScene) aLambdaS162S0101000_17.l0).o;
            if (textView2 != null) {
                textView2.setVisibility(8);
            }
            ViewPager viewPager3 = ((InfiniAudioEffectScene) aLambdaS162S0101000_17.l0).e;
            if (viewPager3 != null) {
                viewPager3.setVisibility(0);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS162S0101000_17(ImagesProgressGroupView imagesProgressGroupView, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = imagesProgressGroupView;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS162S0101000_17(EditLyricStickerScene editLyricStickerScene, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = editLyricStickerScene;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS162S0101000_17(ADVEditorPreviewComponent aDVEditorPreviewComponent, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = aDVEditorPreviewComponent;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS162S0101000_17(EditSaveLocalHelper editSaveLocalHelper, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = editSaveLocalHelper;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS162S0101000_17(int i, MultiTrackLayout multiTrackLayout, int i2) {
        super(0);
        this.$t = i2;
        this.i1 = i;
        this.l0 = multiTrackLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS162S0101000_17(int i, EditScroller editScroller, int i2) {
        super(0);
        this.$t = i2;
        this.i1 = i;
        this.l0 = editScroller;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS162S0101000_17(int i, InfiniAudioEffectScene infiniAudioEffectScene, int i2) {
        super(0);
        this.$t = i2;
        this.i1 = i;
        this.l0 = infiniAudioEffectScene;
    }
}
