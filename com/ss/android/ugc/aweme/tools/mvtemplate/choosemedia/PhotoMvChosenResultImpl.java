package com.ss.android.ugc.aweme.tools.mvtemplate.choosemedia;

import X.C0QLQ;
import X.C0R66;
import X.C0RXO;
import X.C0RXP;
import X.C1883160yzn;
import X.C2268221DjV;
import X.C683010Qjw;
import X.InterfaceC679930Qey;
import Y.ACListenerS40S0100000_2;
import android.R;
import android.content.Intent;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.common.base.Stopwatch;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.shortvideo.RecordPerfData;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.mvtemplate.choosemedia.music.AlbumPreMusicComponent;
import com.ss.android.ugc.aweme.shortvideo.performance.AVPerformance;
import com.ss.android.ugc.aweme.shortvideo.uikit.CreativeStyleProgressBuilder;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleProgressFactory;
import com.ss.android.ugc.aweme.tools.mvtemplate.choosemedia.next.PhotoMvGoNextHelper;
import com.ss.ugc.aweme.social.UnModifyPublishParams;
import dmt.av.video.SingleImageCoverBitmapData;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS239S0300000_16;
import kotlin.jvm.internal.ALambdaS290S0300000_16;
import kotlin.jvm.internal.ALambdaS50S1300000_18;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public final class PhotoMvChosenResultImpl implements C0QLQ {
    public final FragmentActivity a;
    public final ObjectContainer b;
    public final boolean c;
    public final Function1<Integer, Unit> d;
    public InterfaceC679930Qey e;
    public boolean f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;

    @Override // X.C0QLQ
    public final boolean LIZIZ() {
        return false;
    }

    @Override // X.C0QLQ
    public final void quit() {
    }

    public final void LJI(int i) {
        InterfaceC679930Qey interfaceC679930Qey;
        ViewGroup viewGroup;
        ViewParent parent = ((View) this.g.getValue()).getParent();
        if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, (View) this.g.getValue());
        }
        InterfaceC679930Qey interfaceC679930Qey2 = this.e;
        if (interfaceC679930Qey2 != null && interfaceC679930Qey2.isShowing() && (interfaceC679930Qey = this.e) != null) {
            interfaceC679930Qey.dismiss();
        }
        Function1<Integer, Unit> function1 = this.d;
        if (function1 != null) {
            function1.invoke(Integer.valueOf(i));
        }
    }

    @Override // X.C0QLQ
    public final void LIZ(Intent data) {
        String str;
        CreativeStyleProgressBuilder.CancelType cancelType;
        Intrinsics.checkNotNullParameter(data, "data");
        AVPerformance.a.step("av_video_edit_first_frame", "PhotoMV#onChosenResultStart");
        Parcelable parcelableExtra = data.getParcelableExtra("key_short_video_context");
        Intrinsics.checkNotNull(parcelableExtra);
        ShortVideoContext shortVideoContext = (ShortVideoContext) parcelableExtra;
        shortVideoContext.E6 = (RecordPerfData) data.getParcelableExtra("extra_record_perf_data");
        boolean booleanExtra = data.getBooleanExtra("extra_is_from_image_collection", false);
        String stringExtra = data.getStringExtra("image_template_model");
        if (stringExtra != null && stringExtra.length() != 0) {
            if (stringExtra.length() != 0) {
                PhotoMvGoNextHelper.LIZ.getClass();
                int iLIZ = PhotoMvGoNextHelper.LIZ(false);
                if (iLIZ == 0) {
                    str = (String) this.h.getValue();
                } else {
                    str = (String) this.j.getValue();
                }
                if (!booleanExtra && iLIZ == 1) {
                    str = (String) this.i.getValue();
                }
                ACListenerS40S0100000_2 aCListenerS40S0100000_2 = new ACListenerS40S0100000_2(this, 4335);
                if (!this.a.isFinishing()) {
                    if (this.e == null) {
                        FragmentActivity fragmentActivity = this.a;
                        CreativeStyleProgressBuilder creativeStyleProgressBuilder = new CreativeStyleProgressBuilder();
                        C1883160yzn c1883160yzn = creativeStyleProgressBuilder.LIZ;
                        c1883160yzn.LIZJ = str;
                        c1883160yzn.LJII = aCListenerS40S0100000_2;
                        if (Intrinsics.areEqual(str, this.h.getValue())) {
                            cancelType = CreativeStyleProgressBuilder.CancelType.VISIBLE;
                        } else {
                            cancelType = CreativeStyleProgressBuilder.CancelType.GONE;
                        }
                        creativeStyleProgressBuilder.LIZ(cancelType);
                        this.e = CreativeStyleProgressFactory.LIZ(fragmentActivity, 1201, creativeStyleProgressBuilder);
                    }
                    InterfaceC679930Qey interfaceC679930Qey = this.e;
                    if (interfaceC679930Qey != null) {
                        interfaceC679930Qey.show();
                    }
                }
            }
            C2268221DjV.LIZ().LJLLI().LIZIZ();
            C2268221DjV.LIZ().LJLLI().LIZ(stringExtra, new ALambdaS50S1300000_18(shortVideoContext, data, stringExtra, this, 6));
            return;
        }
        LJFF(data, shortVideoContext);
    }

    public PhotoMvChosenResultImpl(FragmentActivity activity, Function1 function1) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.a = activity;
        this.b = null;
        this.c = false;
        this.d = function1;
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 1092));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 1090));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 1091));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 1086));
    }

    public final void LJFF(Intent intent, final ShortVideoContext shortVideoContext) {
        boolean z;
        Boolean boolValueOf;
        AlbumPreMusicComponent albumPreMusicComponent;
        AlbumPreMusicComponent albumPreMusicComponent2;
        AlbumPreMusicComponent albumPreMusicComponent3;
        AlbumPreMusicComponent albumPreMusicComponent4;
        ObjectContainer objectContainer = this.b;
        if (objectContainer != null && (albumPreMusicComponent4 = (AlbumPreMusicComponent) objectContainer.LJIILIIL(null, AlbumPreMusicComponent.class)) != null) {
            z = albumPreMusicComponent4.f;
        } else {
            z = true;
        }
        ArrayList<MediaModel> parcelableArrayListExtra = intent.getParcelableArrayListExtra("key_choose_media_data");
        if (parcelableArrayListExtra == null) {
            return;
        }
        boolean booleanExtra = intent.getBooleanExtra("extra_is_from_image_collection", false);
        boolean booleanExtra2 = intent.getBooleanExtra("extra_is_from_smart_movie", false);
        boolean booleanExtra3 = intent.getBooleanExtra("extra_is_from_image_edit_page", false);
        boolean booleanExtra4 = intent.getBooleanExtra("extra_is_images_force_landing_video_editing_page", false);
        ArrayList<String> arrayList = (ArrayList) intent.getSerializableExtra("extra_images_force_landing_origin_images");
        int intExtra = intent.getIntExtra("key_choose_media_item_size", 0);
        final boolean booleanExtra5 = intent.getBooleanExtra("force_landing_image_mode", false);
        final boolean booleanExtra6 = intent.getBooleanExtra("force_landing_image_mode_can_switch_video", true);
        boolean booleanExtra7 = intent.getBooleanExtra("extra_download_media_pic_type", false);
        String stringExtra = intent.getStringExtra("image_filter_id_from_external");
        String str = "";
        if (stringExtra == null) {
            stringExtra = "";
        }
        String stringExtra2 = intent.getStringExtra("music_id");
        if (intent.hasExtra("extra_is_movie_studio_mode")) {
            boolValueOf = Boolean.valueOf(intent.getBooleanExtra("extra_is_movie_studio_mode", false));
        } else {
            boolValueOf = null;
        }
        String stringExtra3 = intent.getStringExtra("material_source");
        if (stringExtra3 != null) {
            str = stringExtra3;
        }
        boolean zAreEqual = Intrinsics.areEqual(str, "multi_photo_tab");
        shortVideoContext.t6 = zAreEqual;
        if (intent.hasExtra("image_template_id")) {
            shortVideoContext.B6 = intent.getStringExtra("image_template_id");
        }
        if (!TextUtils.isEmpty(stringExtra2)) {
            shortVideoContext.d = stringExtra2;
        }
        shortVideoContext.t6 = zAreEqual;
        shortVideoContext.s6 = boolValueOf;
        shortVideoContext.G5 = parcelableArrayListExtra;
        shortVideoContext.I5 = booleanExtra;
        shortVideoContext.J5 = booleanExtra2;
        shortVideoContext.K5 = booleanExtra4;
        shortVideoContext.f12357Y.setDownloadMediaPicType(booleanExtra7);
        shortVideoContext.L5 = booleanExtra3;
        shortVideoContext.M5 = arrayList;
        shortVideoContext.C6 = stringExtra;
        shortVideoContext.D6 = str;
        shortVideoContext.k = (UnModifyPublishParams) intent.getParcelableExtra("unmodifiable_publish_params");
        if (parcelableArrayListExtra.size() == 1 && !parcelableArrayListExtra.get(0).isVideoType() && parcelableArrayListExtra.get(0).getRotateDegree() == 0) {
            ObjectContainer objectContainer2 = this.b;
            if (objectContainer2 != null && (albumPreMusicComponent3 = (AlbumPreMusicComponent) objectContainer2.LJIILIIL(null, AlbumPreMusicComponent.class)) != null) {
                albumPreMusicComponent3.f = false;
            }
            String fileLocalUriPath = parcelableArrayListExtra.get(0).getFileLocalUriPath();
            Intrinsics.checkNotNullExpressionValue(fileLocalUriPath, "getFileLocalUriPath(...)");
            shortVideoContext.H5 = new SingleImageCoverBitmapData(fileLocalUriPath, intExtra, (int) parcelableArrayListExtra.get(0).getId(), parcelableArrayListExtra.get(0).getDate(), parcelableArrayListExtra.get(0).getType(), parcelableArrayListExtra.get(0).getWidth(), parcelableArrayListExtra.get(0).getHeight(), null, LiveAudienceAvatarConfig.DEFAULT, null);
            C0RXO c0rxo = C0RXO.LIZ;
            FragmentActivity fragmentActivity = this.a;
            LifecycleOwner lifecycleOwnerLJIIIIZZ = C0R66.LJIIIIZZ(this.b, fragmentActivity);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(parcelableArrayListExtra.get(0));
            ObjectContainer objectContainer3 = this.b;
            if (objectContainer3 != null) {
                albumPreMusicComponent2 = (AlbumPreMusicComponent) objectContainer3.LJIILIIL(null, AlbumPreMusicComponent.class);
            } else {
                albumPreMusicComponent2 = null;
            }
            C0RXP c0rxp = new C0RXP(fragmentActivity, lifecycleOwnerLJIIIIZZ, shortVideoContext, arrayList2, z, booleanExtra5, booleanExtra6, albumPreMusicComponent2, new ALambdaS900S0100000_16(this, 1164), new ALambdaS847S0100000_16(this, 1087), null);
            c0rxo.getClass();
            C0RXO.LIZ(c0rxp);
            return;
        }
        shortVideoContext.H5 = null;
        if (this.c) {
            ViewGroup viewGroup = (ViewGroup) this.a.findViewById(R.id.content);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams((View) this.g.getValue(), new ViewGroup.LayoutParams(-1, -1));
            ((View) this.g.getValue()).setClickable(true);
            viewGroup.addView((View) this.g.getValue());
        }
        CreativeMonitorExperiment.LJ("import_image_start");
        final Stopwatch stopwatchCreateStarted = Stopwatch.createStarted();
        final boolean z2 = z;
        C683010Qjw.LJ(parcelableArrayListExtra, new ALambdaS847S0100000_16(this, 1089), new Function1<ArrayList<MediaModel>, Unit>() { // from class: com.ss.android.ugc.aweme.tools.mvtemplate.choosemedia.PhotoMvChosenResultImpl$nextStep$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ArrayList<MediaModel> arrayList3) {
                ArrayList<MediaModel> list = arrayList3;
                Intrinsics.checkNotNullParameter(list, "list");
                C0RXO c0rxo2 = C0RXO.LIZ;
                PhotoMvChosenResultImpl photoMvChosenResultImpl = this.this$0;
                FragmentActivity fragmentActivity2 = photoMvChosenResultImpl.a;
                LifecycleOwner lifecycleOwnerLJIIIIZZ2 = C0R66.LJIIIIZZ(photoMvChosenResultImpl.b, fragmentActivity2);
                ShortVideoContext shortVideoContext2 = shortVideoContext;
                boolean z3 = z2;
                boolean z4 = booleanExtra5;
                boolean z5 = booleanExtra6;
                ObjectContainer objectContainer4 = this.this$0.b;
                AlbumPreMusicComponent albumPreMusicComponent5 = null;
                if (objectContainer4 != null) {
                    albumPreMusicComponent5 = (AlbumPreMusicComponent) objectContainer4.LJIILIIL(null, AlbumPreMusicComponent.class);
                }
                C0RXP c0rxp2 = new C0RXP(fragmentActivity2, lifecycleOwnerLJIIIIZZ2, shortVideoContext2, list, z3, z4, z5, albumPreMusicComponent5, new ALambdaS239S0300000_16(this.this$0, (PhotoMvChosenResultImpl) list, (ArrayList<MediaModel>) stopwatchCreateStarted, (Stopwatch) 318), new ALambdaS290S0300000_16(this.this$0, (PhotoMvChosenResultImpl) list, (ArrayList<MediaModel>) stopwatchCreateStarted, (Stopwatch) 36), new ALambdaS847S0100000_16(this.this$0, 1088));
                c0rxo2.getClass();
                C0RXO.LIZ(c0rxp2);
                return Unit.INSTANCE;
            }
        });
        ObjectContainer objectContainer4 = this.b;
        if (objectContainer4 != null && (albumPreMusicComponent = (AlbumPreMusicComponent) objectContainer4.LJIILIIL(null, AlbumPreMusicComponent.class)) != null) {
            albumPreMusicComponent.f = false;
        }
        AVPerformance.a.step("av_video_edit_first_frame", "PhotoMV#onChosenResultEnd");
    }

    public static void LJ(final int i, ArrayList arrayList, Stopwatch stopwatch) {
        if (stopwatch.isRunning()) {
            stopwatch.stop();
        }
        final String str = String.format(Locale.US, "%d", Arrays.copyOf(new Object[]{Long.valueOf(stopwatch.elapsed(TimeUnit.MILLISECONDS))}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        CreativeMonitorExperiment.LJII("import_image_end", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.tools.mvtemplate.choosemedia.PhotoMvChosenResultImpl$mobImportMonitorStatus$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("status", i);
                creativeMobEvent.appendParam("duration", str);
                return Unit.INSTANCE;
            }
        });
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("compile_time", str);
            jSONObject.put("select_count", String.valueOf(arrayList.size()));
            TerminalMonitor.monitorStatusRate("av_ve_import_image_compile", i, jSONObject);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.mv.cho2.pho46", "mimp1mosta", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
