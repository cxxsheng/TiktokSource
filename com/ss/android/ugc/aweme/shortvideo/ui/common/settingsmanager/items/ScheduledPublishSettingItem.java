package com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items;

import X.C0TA2;
import X.C0TA9;
import X.C0TAI;
import X.C0TAO;
import X.C0TB8;
import X.C0TBY;
import X.C0TCR;
import X.C0TCT;
import X.C0TDI;
import X.C0TEY;
import X.C0TEZ;
import X.C512180Jw5;
import X.C746990TBu;
import X.C747000TBv;
import X.C747570TEa;
import X.C747580TEb;
import X.InterfaceC746870TBi;
import X.InterfaceC746880TBj;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.als.LogicComponent;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.publish.EditorNextStepOpt;
import com.ss.android.ugc.aweme.publish.settings.PublishSettingName;
import com.ss.android.ugc.aweme.publish.settingsmanager.bean.DisplayPosition;
import com.ss.android.ugc.aweme.publish.settingsmanager.bean.SettingGroup;
import com.ss.android.ugc.aweme.publish.settingsmanager.items.base.BasePublishSettingItem;
import com.ss.android.ugc.aweme.publish.settingsmanager.monitor.SettingUseDataMonitor;
import com.ss.android.ugc.aweme.shortvideo.scheduledpublish.ScheduledPublishHelper;
import com.ss.android.ugc.aweme.shortvideo.scheduledpublish.ScheduledPublishPoiInfoEnable;
import com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items.base.BasePublishButtonSettingItem;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class ScheduledPublishSettingItem extends BasePublishButtonSettingItem<C0TAO> implements C0TAO {
    public long LJIILJJIL;
    public boolean LJIILL;
    public boolean LJIILLIIL;
    public boolean LJIIZILJ;
    public final C0TA9 LJIJ;
    public final ScheduledPublishSettingItem LJIJI;
    public final C0TCR LJIJJ;
    public final C0TAI LJIJJLI;
    public final MutableLiveData<Integer> LJIL;

    @Override // X.C0TAO
    public final MutableLiveData<Integer> LIZ() {
        return this.LJIL;
    }

    @Override // com.ss.android.ugc.aweme.publish.settingsmanager.items.base.BasePublishSettingItem
    public final C0TA2 LJIIZILJ() {
        return this.LJIJI;
    }

    @Override // com.ss.android.ugc.aweme.publish.settingsmanager.items.base.BasePublishSettingItem
    public final C0TA9 LJIJ() {
        return this.LJIJ;
    }

    @Override // com.ss.android.ugc.aweme.publish.settingsmanager.items.base.BasePublishSettingItem
    public final C0TAI LJIJI() {
        return this.LJIJJLI;
    }

    @Override // com.ss.android.ugc.aweme.publish.settingsmanager.items.base.BasePublishSettingItem
    public final SettingUseDataMonitor LJIJJ() {
        return this.LJIJJ;
    }

    public final boolean LJJIJIIJIL() {
        if (this.LJIILL && this.LJIILLIIL && this.LJIIZILJ) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items.base.BasePublishButtonSettingItem
    public final C0TEY LJJIIJZLJL() {
        return new C0TEY(new C746990TBu(R.drawable.__res_0x7f082a33), new C0TEZ(new C747570TEa(R.string.__res_0x7f118c99), null, 6), LJJIJIIJI(), new C747570TEa(R.string.__res_0x7f118c99), LJJIJIIJIL());
    }

    public final C0TEZ LJJIJIIJI() {
        String strValueOf;
        String strValueOf2;
        C0TEZ c0tez = new C0TEZ(new C747580TEb("关闭"), null, 6);
        if (this.LJIILJJIL > 0) {
            Date date = new Date(this.LJIILJJIL);
            Calendar calendar = Calendar.getInstance();
            Intrinsics.checkNotNullExpressionValue(calendar, "getInstance(...)");
            calendar.setTime(date);
            int i = calendar.get(2) + 1;
            int i2 = calendar.get(5);
            int i3 = calendar.get(11);
            if (i3 < 10) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append('0');
                sb.append(i3);
                strValueOf = StringBuilderCache.release(sb);
            } else {
                strValueOf = String.valueOf(i3);
            }
            int i4 = calendar.get(12);
            if (i4 < 10) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append('0');
                sb2.append(i4);
                strValueOf2 = StringBuilderCache.release(sb2);
            } else {
                strValueOf2 = String.valueOf(i4);
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(i);
            sb3.append((char) 26376);
            sb3.append(i2);
            sb3.append("日 ");
            sb3.append(strValueOf);
            sb3.append(':');
            sb3.append(strValueOf2);
            sb3.append(" 发布");
            return new C0TEZ(new C747580TEb(StringBuilderCache.release(sb3)), null, 6);
        }
        return c0tez;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.0TCR] */
    public ScheduledPublishSettingItem(C0TDI params) {
        long jLongValue;
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
        Long publicTime = this.LIZ.getPublishModel().getPublicTime();
        if (publicTime != null) {
            jLongValue = publicTime.longValue();
        } else {
            jLongValue = 0;
        }
        this.LJIILJJIL = jLongValue;
        this.LJIILL = true;
        this.LJIILLIIL = true;
        this.LJIIZILJ = true;
        this.LJIJ = new C0TA9(PublishSettingName.SCHEDULED_PUBLISH, new C0TB8() { // from class: X.0TBL
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v10, types: [T, java.lang.Integer] */
            /* JADX WARN: Type inference failed for: r0v12, types: [T, java.lang.Integer] */
            {
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope.getHasMatched()) {
                    callScope.getCallResult().value = 10;
                }
                ((Number) callScope.getCallResult().value).intValue();
                SettingGroup settingGroup = SettingGroup.DEFAULT;
                CallScope callScope2 = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope2.getHasMatched()) {
                    callScope2.getCallResult().value = 5;
                }
                ((Number) callScope2.getCallResult().value).intValue();
            }
        });
        this.LJIJI = this;
        this.LJIJJ = new SettingUseDataMonitor() { // from class: X.0TCR
            @Override // com.ss.android.ugc.aweme.publish.settingsmanager.monitor.SettingUseDataMonitor
            public final boolean LIZIZ() {
                if (this.LIZLLL.LJIILJJIL > 0) {
                    return true;
                }
                return false;
            }

            @Override // com.ss.android.ugc.aweme.publish.settingsmanager.monitor.SettingUseDataMonitor
            public final Pair<Boolean, String> LIZ() {
                boolean z;
                if (this.LIZLLL.LJIILJJIL > 0) {
                    z = true;
                } else {
                    z = false;
                }
                return TuplesKt.to(Boolean.valueOf(z), null);
            }
        };
        this.LJIJJLI = new C0TAI();
        this.LJIL = new MutableLiveData<>();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002a  */
    @Override // com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items.base.BasePublishButtonSettingItem
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIIZ(com.ss.android.ugc.aweme.publish.settingsmanager.bean.DisplayPosition r4) {
        /*
            r3 = this;
            java.lang.String r0 = "position"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            android.content.Context r2 = X.C765500Tth.LIZIZ()
            boolean r0 = r3.LJIIZILJ
            if (r0 != 0) goto L3d
            android.content.Context r1 = X.C765500Tth.LIZIZ()
            r0 = 2131849784(0x7f117238, float:1.9333112E38)
            java.lang.String r1 = r1.getString(r0)
        L18:
            if (r1 == 0) goto L1f
            com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory$ToastScene r0 = com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory.ToastScene.PUBLISH
            com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory.LIZLLL(r2, r1, r0)
        L1f:
            int[] r1 = X.C0TBY.LIZ
            int r0 = r4.ordinal()
            r1 = r1[r0]
            r0 = 1
            if (r1 == r0) goto L3a
            r0 = 2
            if (r1 == r0) goto L37
            java.lang.String r2 = ""
        L2f:
            com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData r1 = r3.LIZ
            java.lang.String r0 = "1"
            com.ss.android.ugc.aweme.shortvideo.scheduledpublish.ScheduledPublishHelper.LIZIZ(r1, r2, r0)
            return
        L37:
            java.lang.String r2 = "video_post_page"
            goto L2f
        L3a:
            java.lang.String r2 = "advance_settings"
            goto L2f
        L3d:
            boolean r0 = r3.LJIILLIIL
            if (r0 == 0) goto L1f
            boolean r0 = r3.LJIILL
            if (r0 != 0) goto L1f
            android.content.Context r1 = X.C765500Tth.LIZIZ()
            r0 = 2131849785(0x7f117239, float:1.9333114E38)
            java.lang.String r1 = r1.getString(r0)
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items.ScheduledPublishSettingItem.LJJIIZ(com.ss.android.ugc.aweme.publish.settingsmanager.bean.DisplayPosition):void");
    }

    public final void LJJIJIL(long j) {
        InterfaceC746870TBi interfaceC746870TBi;
        this.LJIILJJIL = j;
        BasePublishButtonSettingItem.LJJIIJ(this, LJJIJIIJI(), null, false, 27);
        this.LIZ.getPublishModel().setPublicTime(Long.valueOf(j));
        C0TCT c0tct = this.LJIJJLI.LIZ;
        Intrinsics.checkNotNull(c0tct);
        if (EditorNextStepOpt.LIZ().getPublishSettingsLoadDelay()) {
            interfaceC746870TBi = (InterfaceC746870TBi) c0tct.LIZIZ(InterfaceC746870TBi.class);
        } else {
            interfaceC746870TBi = (InterfaceC746870TBi) c0tct.LIZJ(InterfaceC746870TBi.class);
        }
        if (interfaceC746870TBi != null) {
            interfaceC746870TBi.Uv0();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v9 */
    @Override // com.ss.android.ugc.aweme.publish.settingsmanager.items.base.BasePublishSettingItem
    public final void LJJ(LogicComponent pageLifecycleOwner) {
        InterfaceC746880TBj interfaceC746880TBj;
        Object next;
        C0TA2 c0ta2;
        ?? next2;
        InterfaceC746880TBj interfaceC746880TBj2;
        C0TA2 c0ta22;
        Intrinsics.checkNotNullParameter(pageLifecycleOwner, "pageLifecycleOwner");
        this.LJIL.observe(pageLifecycleOwner, new C512180Jw5(new ALambdaS902S0100000_18(this, 360)));
        C747000TBv c747000TBv = this.LIZJ;
        synchronized (c747000TBv) {
            interfaceC746880TBj = null;
            if (c747000TBv.LIZ) {
                Object obj = ((HashMap) c747000TBv.LIZJ).get(InterfaceC746880TBj.class);
                if (!(obj instanceof InterfaceC746880TBj)) {
                    obj = null;
                }
                InterfaceC746880TBj interfaceC746880TBj3 = (InterfaceC746880TBj) obj;
                if (interfaceC746880TBj3 == null) {
                    Iterator it = c747000TBv.LIZIZ.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (((BasePublishSettingItem) next).LJIIZILJ() instanceof InterfaceC746880TBj) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    if (!(next instanceof InterfaceC746880TBj)) {
                        next = null;
                    }
                    interfaceC746880TBj3 = (InterfaceC746880TBj) next;
                    Map<Class<?>, C0TA2> map = c747000TBv.LIZJ;
                    if (interfaceC746880TBj3 == null) {
                        c0ta2 = C747000TBv.LIZLLL;
                    } else {
                        c0ta2 = interfaceC746880TBj3;
                    }
                    ((HashMap) map).put(InterfaceC746880TBj.class, c0ta2);
                    if (interfaceC746880TBj3 != null) {
                    }
                }
                MutableLiveData mutableLiveDataLJIILJJIL = interfaceC746880TBj3.LJIILJJIL();
                if (mutableLiveDataLJIILJJIL != null) {
                    mutableLiveDataLJIILJJIL.observe(pageLifecycleOwner, new C512180Jw5(new ALambdaS902S0100000_18(this, 361)));
                }
            }
        }
        if (1 == ((Number) ScheduledPublishPoiInfoEnable.LIZ.getValue()).intValue()) {
            C747000TBv c747000TBv2 = this.LIZJ;
            synchronized (c747000TBv2) {
                if (c747000TBv2.LIZ) {
                    Object obj2 = ((HashMap) c747000TBv2.LIZJ).get(InterfaceC746880TBj.class);
                    if (!(obj2 instanceof InterfaceC746880TBj)) {
                        obj2 = null;
                    }
                    InterfaceC746880TBj interfaceC746880TBj4 = (InterfaceC746880TBj) obj2;
                    if (interfaceC746880TBj4 == null) {
                        Iterator it2 = c747000TBv2.LIZIZ.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                next2 = it2.next();
                                if (((BasePublishSettingItem) next2).LJIIZILJ() instanceof InterfaceC746880TBj) {
                                    break;
                                }
                            } else {
                                next2 = 0;
                                break;
                            }
                        }
                        if (next2 instanceof InterfaceC746880TBj) {
                            interfaceC746880TBj = next2;
                        }
                        interfaceC746880TBj2 = interfaceC746880TBj;
                        Map<Class<?>, C0TA2> map2 = c747000TBv2.LIZJ;
                        if (interfaceC746880TBj2 == null) {
                            c0ta22 = C747000TBv.LIZLLL;
                        } else {
                            c0ta22 = interfaceC746880TBj2;
                        }
                        ((HashMap) map2).put(InterfaceC746880TBj.class, c0ta22);
                        if (interfaceC746880TBj2 == null) {
                            return;
                        }
                    } else {
                        interfaceC746880TBj2 = interfaceC746880TBj4;
                    }
                    MutableLiveData mutableLiveDataLIZLLL = interfaceC746880TBj2.LIZLLL();
                    if (mutableLiveDataLIZLLL != null) {
                        mutableLiveDataLIZLLL.observe(pageLifecycleOwner, new C512180Jw5(new ALambdaS902S0100000_18(this, 362)));
                    }
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items.base.BasePublishButtonSettingItem
    public final void LJJIIZI(DisplayPosition position, int i) {
        String str;
        Intrinsics.checkNotNullParameter(position, "position");
        C0TCT c0tct = this.LJIJJLI.LIZ;
        Intrinsics.checkNotNull(c0tct);
        InterfaceC746870TBi interfaceC746870TBi = (InterfaceC746870TBi) c0tct.LIZJ(InterfaceC746870TBi.class);
        if (interfaceC746870TBi != null) {
            interfaceC746870TBi.qm(this.LJIILJJIL, new ScheduledPublishSettingItem$onItemClicked$1(this));
        }
        int i2 = C0TBY.LIZ[position.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                str = "";
            } else {
                str = "video_post_page";
            }
        } else {
            str = "advanced_setting";
        }
        ScheduledPublishHelper.LIZIZ(this.LIZ, str, "0");
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items.base.BasePublishButtonSettingItem, com.ss.android.ugc.aweme.publish.settingsmanager.items.base.BasePublishSettingItem
    public final View LJJI(LifecycleOwner containerLifecycleOwner, DisplayPosition position, int i) throws Throwable {
        ViewGroup.LayoutParams layoutParams;
        ConstraintLayout.LayoutParams layoutParams2;
        ConstraintLayout.LayoutParams layoutParams3;
        Intrinsics.checkNotNullParameter(containerLifecycleOwner, "containerLifecycleOwner");
        Intrinsics.checkNotNullParameter(position, "position");
        View viewLJJI = super.LJJI(containerLifecycleOwner, position, i);
        TextView textView = this.LJIIJJI;
        ViewGroup.LayoutParams layoutParams4 = null;
        if (textView != null) {
            layoutParams = textView.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if ((layoutParams instanceof ConstraintLayout.LayoutParams) && (layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams) != null) {
            TextView textView2 = this.LJIIL;
            if (textView2 != null) {
                layoutParams4 = textView2.getLayoutParams();
            }
            if ((layoutParams4 instanceof ConstraintLayout.LayoutParams) && (layoutParams3 = (ConstraintLayout.LayoutParams) layoutParams4) != null) {
                ((ViewGroup.MarginLayoutParams) layoutParams2).width = -2;
                layoutParams2.startToEnd = R.id.wz4;
                layoutParams2.endToStart = -1;
                TextView textView3 = this.LJIIL;
                if (textView3 != null) {
                    textView3.setGravity(8388613);
                }
                ((ViewGroup.MarginLayoutParams) layoutParams3).width = 0;
                layoutParams3.startToEnd = R.id.tv_title;
            }
        }
        return viewLJJI;
    }
}
