package com.ss.android.ugc.aweme.tools.cutsamemv.detail;

import X.C0G0D;
import X.C1113830eyw;
import X.C14JC;
import X.C1795710wik;
import X.C765500Tth;
import Y.AObjectS149S0100000_9;
import Y.AObjectS69S0200000_9;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.material.IFamiliarVideoCutService;
import com.ss.android.ugc.aweme.material.service.FamiliarVideoCutServiceImpl;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.tools.cutsamemv.data.Category;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.CutsameDataItem;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.NewMvItem;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.OldMvDataItem;
import com.ss.android.ugc.aweme.widgetcompat.LineProgressBar;
import com.ss.android.ugc.aweme.widgetcompat.RemoteImageView;
import com.ss.android.ugc.tools.view.style.StyleAlwaysMarqueeTextView;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class MvDetailItemFragment extends Fragment implements SceneInterface {
    public static final /* synthetic */ int M = 0;
    public DmtTextView A;
    public DmtTextView B;
    public DetailViewModel C;
    public boolean D;
    public boolean E;
    public boolean F;
    public boolean G;
    public long H;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f13086J;
    public final Lazy K = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(649));
    public final Lazy L = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 270));
    public NewMvItem c;
    public Category d;
    public int e;
    public String f;
    public String g;
    public String h;
    public String j;
    public C14JC k;
    public StyleAlwaysMarqueeTextView l;

    /* renamed from: m, reason: collision with root package name */
    public DmtTextView f13087m;
    public RemoteImageView n;
    public DmtTextView o;
    public LineProgressBar p;
    public ViewGroup q;
    public ImageView r;
    public RemoteImageView s;

    /* renamed from: t, reason: collision with root package name */
    public SurfaceView f13088t;
    public ImageView u;
    public TextView v;
    public TextView w;
    public ViewGroup x;
    public View y;
    public View z;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/tools/cutsamemv/detail/MvDetailItemFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "MvDetailItemFragment";
    }

    /* JADX WARN: Removed duplicated region for block: B:128:0x0379  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0382  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0391  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x03ce  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x03e0  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x03f4  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x03f9  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x04a0  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x053d  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x0558  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x055b  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x05d3  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x05f2 A[Catch: Exception -> 0x061b, TryCatch #1 {Exception -> 0x061b, blocks: (B:272:0x05d6, B:274:0x05f2, B:278:0x0608, B:279:0x0612), top: B:468:0x05d6 }] */
    /* JADX WARN: Removed duplicated region for block: B:281:0x061a  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x0626  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x0633  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x0636  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x0658  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x0675  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x068a  */
    /* JADX WARN: Removed duplicated region for block: B:379:0x07bb  */
    /* JADX WARN: Removed duplicated region for block: B:421:0x0854  */
    /* JADX WARN: Removed duplicated region for block: B:465:0x08f1 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:478:0x0834 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View onCreateView(android.view.LayoutInflater r24, android.view.ViewGroup r25, android.os.Bundle r26) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 2290
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.cutsamemv.detail.MvDetailItemFragment.onCreateView(android.view.LayoutInflater, android.view.ViewGroup, android.os.Bundle):android.view.View");
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() throws NoSuchMethodException, SecurityException {
        C14JC c14jc;
        super.onPause();
        if (!this.E && (c14jc = this.k) != null) {
            c14jc.pause();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        wV();
        C14JC c14jc = this.k;
        if (c14jc != null) {
            c14jc.release();
        }
    }

    public final User getUser() {
        User author;
        NewMvItem newMvItem = this.c;
        if (newMvItem == null) {
            Intrinsics.throwUninitializedPropertyAccessException("data");
            newMvItem = null;
        }
        CutsameDataItem cutsameDataItem = newMvItem.getCutsameDataItem();
        if (cutsameDataItem != null && (author = cutsameDataItem.getAuthor()) != null) {
            return author;
        }
        NewMvItem newMvItem2 = this.c;
        if (newMvItem2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("data");
            newMvItem2 = null;
        }
        OldMvDataItem oldMvDataItem = newMvItem2.getOldMvDataItem();
        if (oldMvDataItem == null) {
            return null;
        }
        return oldMvDataItem.getAuthor();
    }

    public final void uV() {
        if (!isResumed() || !this.D) {
            return;
        }
        this.E = false;
        C14JC c14jc = this.k;
        if (c14jc != null && !c14jc.LIZJ()) {
            this.H = System.currentTimeMillis();
            C14JC c14jc2 = this.k;
            if (c14jc2 != null) {
                c14jc2.LJI();
            }
            LineProgressBar lineProgressBar = this.p;
            if (lineProgressBar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("loadingBar");
                lineProgressBar = null;
            }
            lineProgressBar.LIZ();
        }
    }

    public final void vV() {
        ImageView imageView = this.u;
        LineProgressBar lineProgressBar = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoFailImg");
            imageView = null;
        }
        imageView.setVisibility(0);
        RemoteImageView remoteImageView = this.s;
        if (remoteImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("imageCover");
            remoteImageView = null;
        }
        remoteImageView.setVisibility(8);
        LineProgressBar lineProgressBar2 = this.p;
        if (lineProgressBar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingBar");
        } else {
            lineProgressBar = lineProgressBar2;
        }
        lineProgressBar.LIZIZ();
    }

    public final void wV() {
        this.E = true;
        C14JC c14jc = this.k;
        if (c14jc != null) {
            c14jc.LIZIZ();
            c14jc.LIZ.stop();
        }
        ImageView imageView = this.r;
        ImageView imageView2 = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivPlay");
            imageView = null;
        }
        imageView.setVisibility(8);
        RemoteImageView remoteImageView = this.s;
        if (remoteImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("imageCover");
            remoteImageView = null;
        }
        remoteImageView.setVisibility(0);
        ImageView imageView3 = this.u;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoFailImg");
        } else {
            imageView2 = imageView3;
        }
        imageView2.setVisibility(8);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        MutableLiveData<Boolean> mutableLiveData;
        MutableLiveData mutableLiveData2;
        C14JC c14jc;
        super.onResume();
        ImageView imageView = this.r;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivPlay");
            imageView = null;
        }
        boolean z = true;
        if (imageView.getVisibility() == 8 && (c14jc = this.k) != null && !c14jc.LIZJ() && this.D) {
            if (this.E) {
                uV();
            } else {
                C14JC c14jc2 = this.k;
                if (c14jc2 != null) {
                    c14jc2.LJI();
                }
            }
        }
        NewMvItem newMvItem = this.c;
        if (newMvItem == null) {
            Intrinsics.throwUninitializedPropertyAccessException("data");
            newMvItem = null;
        }
        if (newMvItem.isJianying()) {
            IFamiliarVideoCutService iFamiliarVideoCutServiceLJIJJ = FamiliarVideoCutServiceImpl.LJIJJ();
            Intrinsics.checkNotNullExpressionValue(iFamiliarVideoCutServiceLJIJJ, "getService(...)");
            boolean zLJIILJJIL = iFamiliarVideoCutServiceLJIJJ.LJIILJJIL(C765500Tth.LIZIZ());
            DetailViewModel detailViewModel = this.C;
            if (detailViewModel != null && (mutableLiveData = detailViewModel.i) != null) {
                if (zLJIILJJIL || (mutableLiveData2 = detailViewModel.h) == null || mutableLiveData2.getValue() == 0) {
                    z = false;
                }
                mutableLiveData.setValue(Boolean.valueOf(z));
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStart() {
        C14JC c14jc;
        super.onStart();
        NewMvItem newMvItem = this.c;
        NewMvItem newMvItem2 = null;
        if (newMvItem == null) {
            Intrinsics.throwUninitializedPropertyAccessException("data");
            newMvItem = null;
        }
        Video video = newMvItem.getVideo();
        Intrinsics.checkNotNullParameter(video, "<this>");
        if (video.getPlayAddr() != null && (!C0G0D.LIZIZ(video.getPlayAddr().getUrlList()).isEmpty())) {
            Context context = getContext();
            if (context != null) {
                SurfaceView surfaceView = this.f13088t;
                if (surfaceView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("surfaceView");
                    surfaceView = null;
                }
                SurfaceHolder holder = surfaceView.getHolder();
                Intrinsics.checkNotNullExpressionValue(holder, "getHolder(...)");
                c14jc = new C14JC(context, holder);
            } else {
                c14jc = null;
            }
            this.k = c14jc;
            if (c14jc != null) {
                c14jc.LJ((C1795710wik) this.L.getValue());
            }
            C14JC c14jc2 = this.k;
            if (c14jc2 != null) {
                NewMvItem newMvItem3 = this.c;
                if (newMvItem3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("data");
                } else {
                    newMvItem2 = newMvItem3;
                }
                c14jc2.LIZ(newMvItem2.getVideo());
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        NewMvItem newMvItem;
        String stringExtra;
        Category category;
        int i;
        String string;
        String string2;
        Intent intent;
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        Bundle arguments = getArguments();
        if (arguments == null || (newMvItem = (NewMvItem) arguments.getParcelable("new_mv_item")) == null) {
            newMvItem = new NewMvItem(0, -1L, new Video(), false, null, null, new ArrayList(), "", false, null, null, null);
        }
        this.c = newMvItem;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("init data item = ");
        NewMvItem newMvItem2 = this.c;
        String string3 = null;
        if (newMvItem2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("data");
            newMvItem2 = null;
        }
        sb.append(newMvItem2);
        C1113830eyw.LIZ("MvDetailItemFragment", StringBuilderCache.release(sb));
        FragmentActivity activity = getActivity();
        if (activity != null && (intent = activity.getIntent()) != null) {
            stringExtra = intent.getStringExtra("enter_from");
        } else {
            stringExtra = null;
        }
        this.g = stringExtra;
        if (context instanceof FragmentActivity) {
            DetailViewModel detailViewModel = (DetailViewModel) ViewModelProviders.of((FragmentActivity) context).get(DetailViewModel.class);
            detailViewModel.Yk1().observe(this, new AObjectS69S0200000_9(detailViewModel, this, 2));
            ((LiveData) detailViewModel.a.getValue()).observe(this, new AObjectS149S0100000_9(this, 25));
            ((LiveData) detailViewModel.c.getValue()).observe(this, new AObjectS149S0100000_9(this, 26));
            this.C = detailViewModel;
        }
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            category = (Category) arguments2.getParcelable("key_category");
        } else {
            category = null;
        }
        this.d = category;
        Bundle arguments3 = getArguments();
        if (arguments3 != null) {
            i = arguments3.getInt("key_position");
        } else {
            i = 0;
        }
        this.e = i;
        Bundle arguments4 = getArguments();
        if (arguments4 != null) {
            string = arguments4.getString("key_mv_source");
        } else {
            string = null;
        }
        this.f = string;
        Bundle arguments5 = getArguments();
        if (arguments5 != null) {
            string2 = arguments5.getString("enter_method");
        } else {
            string2 = null;
        }
        this.h = string2;
        Bundle arguments6 = getArguments();
        if (arguments6 != null) {
            string3 = arguments6.getString("key_from_group_id");
        }
        this.j = string3;
    }

    public final void xV(int i, int i2, View view) {
        int screenHeight;
        int screenWidth;
        if (i > 0 && i2 > 0) {
            if (view.getHeight() > 0) {
                screenHeight = view.getHeight();
            } else {
                screenHeight = UIUtils.getScreenHeight(requireActivity());
            }
            if (view.getWidth() > 0) {
                screenWidth = view.getWidth();
            } else {
                screenWidth = UIUtils.getScreenWidth(requireActivity());
            }
            float f = i2;
            float f2 = i;
            float f3 = (screenWidth * f) / f2;
            float f4 = screenHeight;
            if (f3 < f4 && f / 16 < f2 / 9) {
                screenHeight = (int) f3;
            } else {
                screenWidth = (int) ((f4 * f2) / f);
            }
            UIUtils.updateLayout(view, screenWidth, screenHeight);
        }
    }
}
