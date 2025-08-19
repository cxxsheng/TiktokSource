package com.dragon.reader.lib.drawlevel.view;

import X.C0XNL;
import X.C2216191Bhm;
import X.C2216791Bik;
import X.C2216801Bil;
import X.C2216811Bim;
import X.C2216861Bir;
import Y.AConsumerS291S0200000_47;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.util.AttributeSet;
import android.view.DisplayCutout;
import android.view.MotionEvent;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import com.bytedance.android.replay.ReplayContext;
import com.dragon.reader.lib.ReaderClient;
import com.dragon.reader.lib.dispatcher.IReceiver;
import com.dragon.reader.lib.dispatcher.config.SimpleConfigChangeListener;
import com.dragon.reader.lib.model.ChapterChangedArgs;
import com.dragon.reader.lib.model.ClearArgs;
import com.dragon.reader.lib.model.ProgressData;
import com.dragon.reader.lib.model.ReaderInitArgs;
import com.dragon.reader.lib.model.TaskEndArgs;
import com.dragon.reader.lib.pager.Direction;
import com.dragon.reader.lib.pager.FramePager;
import com.dragon.reader.lib.pager.OnFrameClickInterceptor;
import com.dragon.reader.lib.pager.PagerClickArgs;
import com.dragon.reader.lib.parserlevel.model.page.IDragonPage;
import com.dragon.reader.lib.support.framechange.IFrameChange;
import com.dragon.reader.lib.support.framechange.TextSizeChange;
import com.dragon.reader.lib.util.ConcaveScreenUtils;
import com.dragon.reader.lib.util.ReaderLog;
import com.dragon.reader.lib.util.ReaderUtils;
import defpackage.v2;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import java.text.DateFormat;
import java.util.HashMap;
import kotlin.Triple;

/* loaded from: classes43.dex */
public abstract class AbsReaderLayout extends FrameLayout implements OnFrameClickInterceptor {
    public final C2216801Bil a;
    public final FramePager framePager;
    public ReaderClient readerClient;

    public boolean com_dragon_reader_lib_drawlevel_view_AbsReaderLayout__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    public abstract FramePager createFramePager();

    public abstract int getLayoutId();

    public void hideAutoReadSettingLayout() {
    }

    public void hideSpeedSettingLayout() {
    }

    public abstract void initializeView(ReaderClient readerClient);

    public abstract void onFixConcave(int i);

    @Override // com.dragon.reader.lib.pager.OnFrameClickInterceptor
    public boolean onInterceptMiddleClick(PagerClickArgs pagerClickArgs) {
        return false;
    }

    @Override // com.dragon.reader.lib.pager.OnFrameClickInterceptor
    public boolean onInterceptNextClick(PagerClickArgs pagerClickArgs) {
        return false;
    }

    @Override // com.dragon.reader.lib.pager.OnFrameClickInterceptor
    public boolean onInterceptPreviousClick(PagerClickArgs pagerClickArgs) {
        return false;
    }

    public abstract void onPageTurnModeChanged(boolean z);

    public abstract void readerInitError(Throwable th);

    public abstract void readerInitSuccess();

    public abstract void readerLoading();

    public void showAutoReadSettingLayout() {
    }

    public void showSpeedSettingLayout() {
    }

    public abstract void updateEyeProtection();

    public FramePager getPager() {
        return this.framePager;
    }

    public ReaderClient getReaderClient() {
        return this.readerClient;
    }

    public Activity getActivity() {
        return ReaderUtils.getActivity(getContext());
    }

    public Single<Integer> getConcaveHeight() {
        return Single.create(new SingleOnSubscribe<Integer>() { // from class: X.1BjC
            @Override // io.reactivex.SingleOnSubscribe
            public final void subscribe(SingleEmitter<Integer> singleEmitter) {
                DisplayCutout displayCutout;
                if (Build.VERSION.SDK_INT >= 28) {
                    WindowInsets rootWindowInsets = this.LIZ.getRootWindowInsets();
                    if (rootWindowInsets != null && (displayCutout = rootWindowInsets.getDisplayCutout()) != null) {
                        int safeInsetTop = displayCutout.getSafeInsetTop();
                        ReaderLog.i("挖孔高度为: %d", Integer.valueOf(safeInsetTop));
                        singleEmitter.onSuccess(Integer.valueOf(safeInsetTop));
                        return;
                    }
                    singleEmitter.onSuccess(0);
                    return;
                }
                if (ConcaveScreenUtils.isConcaveDevice(this.LIZ.getContext())) {
                    int concaveHeight = (int) ConcaveScreenUtils.getConcaveHeight(this.LIZ.getContext(), false);
                    ReaderLog.i("挖孔高度为: %d", Integer.valueOf(concaveHeight));
                    singleEmitter.onSuccess(Integer.valueOf(concaveHeight));
                    return;
                }
                singleEmitter.onSuccess(0);
            }
        });
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ReaderClient readerClient = this.readerClient;
        if (readerClient != null) {
            readerClient.getConfigObservable().unregister(this.a);
        }
    }

    public void updateThemeLayout() {
        boolean z;
        this.framePager.setBackground(this.readerClient.getReaderConfig().getBackground());
        this.readerClient.getFrameController().notifyThemeChanged();
        Window window = getActivity().getWindow();
        if (this.readerClient.getReaderConfig().getTheme() != 5) {
            z = true;
        } else {
            z = false;
        }
        ReaderUtils.LIZIZ(window, z);
    }

    public void onAutoPageStateChanged(int i) {
        setAutoPageStateChanged(i);
    }

    public AbsReaderLayout(Context context) {
        this(context, null);
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        handleWindowFocusChanged(z);
    }

    public Triple<Object, Direction, Boolean> isOperationBlocked(Direction direction) {
        return this.readerClient.getFrameController().isOperationBlocked(direction);
    }

    public void initFramePager(ReaderClient readerClient) {
        this.framePager.setPageTurnMode(readerClient.getReaderConfig().getPageTurnMode());
        this.framePager.setController(readerClient.getFrameController());
        this.framePager.setFrameClickListener(readerClient.i);
    }

    public void initReceivers(final ReaderClient readerClient) {
        readerClient.getRawDataObservable().register(new IReceiver<ReaderInitArgs>() { // from class: X.1Bii
            @Override // com.dragon.reader.lib.dispatcher.IReceiver
            public final void onReceive(ReaderInitArgs readerInitArgs) {
                ReaderInitArgs readerInitArgs2 = readerInitArgs;
                if (readerInitArgs2.LIZ) {
                    this.a.readerLoading();
                } else if (readerInitArgs2.isInitSuccess()) {
                    this.a.readerInitSuccess();
                } else {
                    this.a.readerInitError(readerInitArgs2.LIZIZ);
                }
            }
        });
        readerClient.getRawDataObservable().register(new IReceiver<TaskEndArgs>() { // from class: X.1Bhh
            @Override // com.dragon.reader.lib.dispatcher.IReceiver
            public final void onReceive(TaskEndArgs taskEndArgs) {
                TaskEndArgs taskEndArgs2 = taskEndArgs;
                IDragonPage currentPageData = readerClient.getFrameController().getCurrentPageData();
                if (currentPageData != null) {
                    readerClient.getBookProviderProxy().setProgress(new ProgressData(currentPageData.getChapterId(), currentPageData.getIndex()), taskEndArgs2.getType());
                }
            }
        });
        readerClient.getRawDataObservable().register(new IReceiver<ChapterChangedArgs>() { // from class: X.1BhL
            @Override // com.dragon.reader.lib.dispatcher.IReceiver
            public final void onReceive(ChapterChangedArgs chapterChangedArgs) {
                readerClient.f.onHandleChapterChange(chapterChangedArgs);
            }
        });
        this.readerClient.getConfigObservable().register(this.a);
    }

    public void initialize(ReaderClient readerClient) {
        this.readerClient = readerClient;
        initReceivers(readerClient);
        updateEyeProtection();
        if (readerClient.getReaderConfig().getConcaveHeight() == 0) {
            getConcaveHeight().subscribe(new AConsumerS291S0200000_47(this, readerClient, 0));
        }
        initFramePager(readerClient);
        initializeView(readerClient);
        updateThemeLayout();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(com_dragon_reader_lib_drawlevel_view_AbsReaderLayout__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                }
            } catch (Exception unused) {
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void handleWindowFocusChanged(boolean z) {
        if (z) {
            if (!this.framePager.j.LJIIL()) {
                ReaderLog.i("划线状态，不恢复自动翻页", new Object[0]);
                return;
            } else {
                if (this.framePager.isAutoPagePause()) {
                    ReaderLog.i("页面获得焦点，恢复自动翻页", new Object[0]);
                    this.framePager.startAutoPage();
                    return;
                }
                return;
            }
        }
        if (this.framePager.isAutoPageRunning()) {
            ReaderLog.i("页面失去焦点，暂停自动翻页", new Object[0]);
            this.framePager.pauseAutoPage();
        }
    }

    private void setAutoPageStateChanged(int i) {
        ReaderLog.i("接收到自动翻页状态的广播, targetState = %d", Integer.valueOf(i));
        if (i == 0) {
            C2216861Bir c2216861Bir = this.framePager.i;
            ValueAnimator valueAnimator = c2216861Bir.LJFF;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                c2216861Bir.LJFF.cancel();
            }
            c2216861Bir.LJII = 0L;
            c2216861Bir.LIZIZ = 0;
            hideAutoReadSettingLayout();
            hideSpeedSettingLayout();
            this.readerClient.getReaderConfig().setPageTurnMode(this.readerClient.getReaderConfig().getOriginalPageTurnMode());
            return;
        }
        if (i == 1) {
            if (this.readerClient.getReaderConfig().isUpDownPageMode()) {
                this.readerClient.getReaderConfig().setPageTurnMode(5);
                ReaderLog.i("开始启动自动阅读", new Object[0]);
                this.framePager.startAutoPage();
                showAutoReadSettingLayout();
                return;
            }
            this.readerClient.getReaderConfig().setPageTurnMode(5);
            showAutoReadSettingLayout();
            ReaderLog.i("注册TaskEndArgs以便启动自动阅读", new Object[0]);
            this.readerClient.getRawDataObservable().register(new C2216811Bim(this));
            return;
        }
        if (i != 2) {
            return;
        }
        this.framePager.pauseAutoPage();
    }

    public AbsReaderLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void onPageTurnModeChanged(int i, int i2) {
        boolean z;
        boolean zIsUpDownPageMode = this.readerClient.getReaderConfig().isUpDownPageMode();
        HashMap<String, DateFormat> map = ReaderUtils.LIZ;
        if (i != 4 && i != 5) {
            z = false;
        } else {
            z = true;
        }
        this.framePager.setPageTurnMode(i2);
        if (zIsUpDownPageMode || z) {
            this.readerClient.getFrameController().rePaging(new ClearArgs(), new C2216191Bhm(i));
            onPageTurnModeChanged(zIsUpDownPageMode);
        }
    }

    public void inflateContentView(Context context, AttributeSet attributeSet, int i) {
        FrameLayout.inflate(context, getLayoutId(), this);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.1Bil] */
    public AbsReaderLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = new SimpleConfigChangeListener() { // from class: X.1Bil
            @Override // com.dragon.reader.lib.dispatcher.config.SimpleConfigChangeListener, com.dragon.reader.lib.dispatcher.config.IConfigChangedListener
            public final void onEyeProtectionChanged() {
                this.a.updateEyeProtection();
            }

            @Override // com.dragon.reader.lib.dispatcher.config.SimpleConfigChangeListener, com.dragon.reader.lib.dispatcher.config.IConfigChangedListener
            public final void onAutoPageStateChanged(int i2) {
                this.a.onAutoPageStateChanged(i2);
            }

            @Override // com.dragon.reader.lib.dispatcher.config.SimpleConfigChangeListener, com.dragon.reader.lib.dispatcher.config.IConfigChangedListener
            public final void onThemeChanged(int i2) {
                this.a.updateThemeLayout();
            }

            @Override // com.dragon.reader.lib.dispatcher.config.SimpleConfigChangeListener, com.dragon.reader.lib.dispatcher.config.IConfigChangedListener
            public final void onAutoPageSpeedChanged(int i2) {
                this.a.readerClient.getReaderConfig().setAutoPageSpeedGear(i2);
                this.a.framePager.setSpeedGear(i2);
            }

            @Override // com.dragon.reader.lib.dispatcher.config.SimpleConfigChangeListener, com.dragon.reader.lib.dispatcher.config.IConfigChangedListener
            public final void onFontStyleChanged(String str) {
                this.a.readerClient.getFrameController().rePaging(new ClearArgs(), new IFrameChange() { // from class: X.1Bio
                });
            }

            @Override // com.dragon.reader.lib.dispatcher.config.SimpleConfigChangeListener, com.dragon.reader.lib.dispatcher.config.IConfigChangedListener
            public final void onLineSpaceChanged(int i2) {
                this.a.readerClient.getFrameController().rePaging(new ClearArgs(), new IFrameChange() { // from class: X.1Bip
                });
            }

            @Override // com.dragon.reader.lib.dispatcher.config.SimpleConfigChangeListener, com.dragon.reader.lib.dispatcher.config.IConfigChangedListener
            public final void onPageTurnModeChanged(int i2, int i3) {
                this.a.onPageTurnModeChanged(i2, i3);
            }

            @Override // com.dragon.reader.lib.dispatcher.config.SimpleConfigChangeListener, com.dragon.reader.lib.dispatcher.config.IConfigChangedListener
            public final void onTextSizeChanged(int i2, int i3) {
                this.a.readerClient.getFrameController().rePaging(new ClearArgs(), new TextSizeChange(i3));
            }
        };
        inflateContentView(context, attributeSet, i);
        this.framePager = createFramePager();
        ViewCompat.setOnApplyWindowInsetsListener(this, new C2216791Bik(this));
    }
}
