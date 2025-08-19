package com.fackbook.imagepipeline;

import X.AbstractC1888610z8a;
import X.C1889540zA5;
import X.C1890080zAx;
import X.C1890410zBU;
import X.C1890470zBa;
import X.C1890490zBc;
import X.C1890500zBd;
import X.C1890530zBg;
import X.C1890810zC8;
import X.InterfaceC1889020z9F;
import X.InterfaceC1889190z9W;
import android.content.Context;
import android.graphics.Bitmap;
import com.facebook.cache.disk.DiskCacheConfig;
import com.facebook.imagepipeline.cache.DefaultCacheKeyFactory;
import com.facebook.imagepipeline.core.ExecutorSupplier;
import com.facebook.imagepipeline.core.ImagePipelineExperiments;
import com.facebook.imagepipeline.core.ImagePipelineFactory;
import com.facebook.imagepipeline.decoder.ImageDecoderConfig;
import com.facebook.imagepipeline.listener.RequestListener;
import java.util.HashMap;
import java.util.Set;

/* loaded from: classes32.dex */
public interface IImagePipelineOutService {
    Bitmap.Config LIZ();

    C1890810zC8 LIZIZ();

    Long LIZJ();

    C1890470zBa LIZLLL();

    C1890080zAx LJ();

    Boolean LJFF();

    C1890500zBd LJI();

    Integer LJII();

    void LJIIIIZZ();

    Boolean LJIIIZ();

    DiskCacheConfig LJIIJ();

    Boolean LJIIJJI();

    Boolean LJIIL();

    ExecutorSupplier LJIILIIL();

    Boolean LJIILJJIL();

    Boolean LJIILL();

    C1889540zA5 LJIILLIIL();

    HashMap<String, DiskCacheConfig> LJIIZILJ();

    InterfaceC1889020z9F LJIJ();

    AbstractC1888610z8a LJIJI();

    Set<RequestListener> LJIJJ();

    ImagePipelineExperiments LJIJJLI();

    Boolean LJIL();

    Boolean LJJ();

    C1890470zBa LJJI();

    InterfaceC1889190z9W LJJIFFI();

    C1890410zBU LJJII();

    Boolean LJJIII();

    Integer LJJIIJ();

    C1890470zBa LJJIIJZLJL();

    void LJJIIZ();

    DefaultCacheKeyFactory LJJIIZI();

    void LJJIJ();

    DiskCacheConfig LJJIJIIJI();

    Boolean LJJIJIIJIL();

    ImagePipelineFactory LJJIJIL();

    Boolean LJJIJL();

    C1890530zBg LJJIJLIJ();

    ImageDecoderConfig LJJIL();

    Boolean LJJIZ();

    Boolean LJJJ();

    Boolean LJJJI();

    void LJJJIL();

    C1890490zBc LJJJJ();

    Context getContext();
}
