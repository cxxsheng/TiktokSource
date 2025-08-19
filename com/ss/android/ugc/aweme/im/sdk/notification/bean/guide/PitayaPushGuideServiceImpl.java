package com.ss.android.ugc.aweme.im.sdk.notification.bean.guide;

import X.C15EI;
import X.C1750190vXK;
import X.C1866710yZG;
import Y.AConsumerS129S0100000_42;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.sdk.utils.TimeUtils;
import com.ss.android.ugc.aweme.im.service.IPitayaPushGuideService;
import com.ss.android.ugc.awemepushapi.PushGuideHeaderContentModel;
import com.ss.android.ugc.awemepushapi.PushGuideMessage;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.subjects.PublishSubject;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class PitayaPushGuideServiceImpl implements IPitayaPushGuideService {
    public static volatile PitayaPushGuideServiceImpl LJIIIZ;
    public final String LIZ = "com.bytedance.aweme.smart_client_plugin";
    public final List<String> LIZIZ = new ArrayList();
    public final PublishSubject<C15EI> LIZJ;
    public final List<PushGuideHeaderContentModel> LIZLLL;
    public final Map<String, WeakReference<Fragment>> LJ;
    public final Map<String, WeakReference<Function1<Boolean, Unit>>> LJFF;
    public final Map<String, WeakReference<Function0<Unit>>> LJI;
    public final Map<String, WeakReference<DialogFragment>> LJII;
    public final Map<String, String> LJIIIIZZ;

    public static PitayaPushGuideServiceImpl LIZLLL() {
        if (LJIIIZ == null) {
            synchronized (PitayaPushGuideServiceImpl.class) {
                if (LJIIIZ == null) {
                    LJIIIZ = new PitayaPushGuideServiceImpl();
                }
            }
        }
        return LJIIIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.service.IPitayaPushGuideService
    public final DialogFragment LIZJ() {
        Reference reference;
        Map<String, WeakReference<DialogFragment>> map = this.LJII;
        if (map != null && (reference = (Reference) ((LinkedHashMap) map).get("chat")) != null) {
            return (DialogFragment) reference.get();
        }
        return null;
    }

    public PitayaPushGuideServiceImpl() {
        PublishSubject<C15EI> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.LIZJ = publishSubjectCreate;
        this.LIZLLL = new ArrayList();
        this.LJ = new LinkedHashMap();
        this.LJFF = new LinkedHashMap();
        this.LJI = new LinkedHashMap();
        this.LJII = new LinkedHashMap();
        this.LJIIIIZZ = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("after_share_im", "show_after_share_im"), TuplesKt.to("back_to_message_tab_from_chat", "back_to_message_tab_from_chat"), TuplesKt.to("enter_im_chat", "enter_chat_trigger_push_guide_alert"));
    }

    @Override // com.ss.android.ugc.aweme.im.service.IPitayaPushGuideService
    public final void LIZ(final String scene, final String str, final Function1<? super PushGuideMessage, PushGuideMessage> function1) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (((ArrayList) this.LIZIZ).contains(scene)) {
            return;
        }
        ((ArrayList) this.LIZIZ).add(scene);
        PlatformAbility.LIZIZ.getAwemePush().LJIIIZ(scene, new ALambdaS926S0100000_42(this, 281));
        this.LIZJ.observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS129S0100000_42((Function1) new Function1<C15EI, Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PitayaPushGuideServiceImpl$register$disposable$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            /* JADX WARN: Removed duplicated region for block: B:50:0x00f1  */
            @Override // kotlin.jvm.functions.Function1
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ kotlin.Unit invoke(X.C15EI r11) {
                /*
                    Method dump skipped, instructions count: 271
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PitayaPushGuideServiceImpl$register$disposable$1.invoke(java.lang.Object):java.lang.Object");
            }
        }, 59));
    }

    @Override // com.ss.android.ugc.aweme.im.service.IPitayaPushGuideService
    public final void LIZIZ(String scene, Fragment fragment, List<PushGuideHeaderContentModel> extras, Map<String, String> map, Function1<? super Boolean, Unit> function1, Function0<Unit> function0) {
        Function1 function12;
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(extras, "extras");
        if (function1 != null) {
            this.LJFF.put(scene, new WeakReference<>(function1));
        }
        if (!PlatformAbility.LIZIZ.getPlugin().checkPluginLoaded(this.LIZ)) {
            Reference reference = (Reference) ((LinkedHashMap) this.LJFF).get(scene);
            if (reference != null && (function12 = (Function1) reference.get()) != null) {
                function12.invoke(Boolean.FALSE);
                return;
            }
            return;
        }
        ((ArrayList) this.LIZLLL).clear();
        ((ArrayList) this.LIZLLL).addAll(extras);
        if (fragment != null) {
            this.LJ.put(scene, new WeakReference<>(fragment));
        }
        if (function0 != null) {
            this.LJI.put(scene, new WeakReference<>(function0));
        }
        String str = this.LJIIIIZZ.get(scene);
        if (str == null) {
            return;
        }
        if (map != null) {
            C1866710yZG.LJFF(str, map);
        } else {
            C1866710yZG.onEventV3(str);
        }
        if (Intrinsics.areEqual(scene, "enter_im_chat")) {
            IMKevaConfig.Companion.getClass();
            C1750190vXK.LIZ().setPushGuideLogTime(TimeUtils.getServerTimeMillis());
        }
    }
}
