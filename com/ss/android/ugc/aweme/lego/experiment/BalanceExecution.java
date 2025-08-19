package com.ss.android.ugc.aweme.lego.experiment;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes21.dex */
public final class BalanceExecution {

    @SerializedName(alternate = {"ex"}, value = "expiration")
    public long expiration;
    public int id;

    @SerializedName(alternate = {"ih"}, value = "immediately_weight_high")
    public double immediatelyWeightHigh;

    @SerializedName(alternate = {"il"}, value = "immediately_weight_low")
    public double immediatelyWeightLow;

    @SerializedName(alternate = {"in"}, value = "immediately_weight_normal")
    public double immediatelyWeightNormal;

    @SerializedName("max")
    public long max;

    @SerializedName("min")
    public long min;

    @SerializedName(alternate = {"dh"}, value = "normal_default_weight_high")
    public double normalDefaultWeightHigh;

    @SerializedName(alternate = {"dl"}, value = "normal_default_weight_low")
    public double normalDefaultWeightLow;

    @SerializedName(alternate = {"dn"}, value = "normal_default_weight_normal")
    public double normalDefaultWeightNormal;

    @SerializedName(alternate = {"t0h"}, value = "normal_high_type0_weight_high")
    public double normalHighType0WeightHigh;

    @SerializedName(alternate = {"t0l"}, value = "normal_high_type0_weight_low")
    public double normalHighType0WeightLow;

    @SerializedName(alternate = {"t0n"}, value = "normal_high_type0_weight_normal")
    public double normalHighType0WeightNormal;

    @SerializedName(alternate = {"t1h"}, value = "normal_high_type1_weight_high")
    public double normalHighType1WeightHigh;

    @SerializedName(alternate = {"t1l"}, value = "normal_high_type1_weight_low")
    public double normalHighType1WeightLow;

    @SerializedName(alternate = {"t1n"}, value = "normal_high_type1_weight_normal")
    public double normalHighType1WeightNormal;

    @SerializedName(alternate = {"hh"}, value = "normal_high_weight_high")
    public double normalHighWeightHigh;

    @SerializedName(alternate = {"hl"}, value = "normal_high_weight_low")
    public double normalHighWeightLow;

    @SerializedName(alternate = {"hn"}, value = "normal_high_weight_normal")
    public double normalHighWeightNormal;

    @SerializedName(alternate = {"lh"}, value = "normal_low_weight_high")
    public double normalLowWeightHigh;

    @SerializedName(alternate = {"ll"}, value = "normal_low_weight_low")
    public double normalLowWeightLow;

    @SerializedName(alternate = {"ln"}, value = "normal_low_weight_normal")
    public double normalLowWeightNormal;

    @SerializedName(alternate = {"h"}, value = "weight_high")
    public double weightHigh;

    @SerializedName(alternate = {"l"}, value = "weight_low")
    public double weightLow;

    @SerializedName(alternate = {"n"}, value = "weight_normal")
    public double weightNormal;

    public final long getExpiration() {
        return this.expiration;
    }

    public final int getId() {
        return this.id;
    }

    public final double getImmediatelyWeightHigh() {
        return this.immediatelyWeightHigh;
    }

    public final double getImmediatelyWeightLow() {
        return this.immediatelyWeightLow;
    }

    public final double getImmediatelyWeightNormal() {
        return this.immediatelyWeightNormal;
    }

    public final long getMax() {
        return this.max;
    }

    public final long getMin() {
        return this.min;
    }

    public final double getNormalDefaultWeightHigh() {
        return this.normalDefaultWeightHigh;
    }

    public final double getNormalDefaultWeightLow() {
        return this.normalDefaultWeightLow;
    }

    public final double getNormalDefaultWeightNormal() {
        return this.normalDefaultWeightNormal;
    }

    public final double getNormalHighType0WeightHigh() {
        return this.normalHighType0WeightHigh;
    }

    public final double getNormalHighType0WeightLow() {
        return this.normalHighType0WeightLow;
    }

    public final double getNormalHighType0WeightNormal() {
        return this.normalHighType0WeightNormal;
    }

    public final double getNormalHighType1WeightHigh() {
        return this.normalHighType1WeightHigh;
    }

    public final double getNormalHighType1WeightLow() {
        return this.normalHighType1WeightLow;
    }

    public final double getNormalHighType1WeightNormal() {
        return this.normalHighType1WeightNormal;
    }

    public final double getNormalHighWeightHigh() {
        return this.normalHighWeightHigh;
    }

    public final double getNormalHighWeightLow() {
        return this.normalHighWeightLow;
    }

    public final double getNormalHighWeightNormal() {
        return this.normalHighWeightNormal;
    }

    public final double getNormalLowWeightHigh() {
        return this.normalLowWeightHigh;
    }

    public final double getNormalLowWeightLow() {
        return this.normalLowWeightLow;
    }

    public final double getNormalLowWeightNormal() {
        return this.normalLowWeightNormal;
    }

    public final double getWeightHigh() {
        return this.weightHigh;
    }

    public final double getWeightLow() {
        return this.weightLow;
    }

    public final double getWeightNormal() {
        return this.weightNormal;
    }

    public String toString() {
        return "BalanceExecution{id=" + this.id + ", ih=" + this.immediatelyWeightHigh + ", in=" + this.immediatelyWeightNormal + ", il=" + this.immediatelyWeightLow + ", hh=" + this.normalHighWeightHigh + ", hn=" + this.normalHighWeightNormal + ", hl=" + this.normalHighWeightLow + ", t1h=" + this.normalHighType1WeightHigh + ", t1n=" + this.normalHighType1WeightNormal + ", t1l=" + this.normalHighType1WeightLow + ", t0h=" + this.normalHighType0WeightHigh + ", t0n=" + this.normalHighType0WeightNormal + ", t0l=" + this.normalHighType0WeightLow + ", dh=" + this.normalDefaultWeightHigh + ", dn=" + this.normalDefaultWeightNormal + ", dl=" + this.normalDefaultWeightLow + ", lh=" + this.normalLowWeightHigh + ", ln=" + this.normalLowWeightNormal + ", ll=" + this.normalLowWeightLow + ", h=" + this.weightHigh + ", n=" + this.weightNormal + ", l=" + this.weightLow + ", min=" + this.min + ", max=" + this.max + ", expiration=" + this.expiration + '}';
    }

    public final void setExpiration(long j) {
        this.expiration = j;
    }

    public final void setId(int i) {
        this.id = i;
    }

    public final void setImmediatelyWeightHigh(double d) {
        this.immediatelyWeightHigh = d;
    }

    public final void setImmediatelyWeightLow(double d) {
        this.immediatelyWeightLow = d;
    }

    public final void setImmediatelyWeightNormal(double d) {
        this.immediatelyWeightNormal = d;
    }

    public final void setMax(long j) {
        this.max = j;
    }

    public final void setMin(long j) {
        this.min = j;
    }

    public final void setNormalDefaultWeightHigh(double d) {
        this.normalDefaultWeightHigh = d;
    }

    public final void setNormalDefaultWeightLow(double d) {
        this.normalDefaultWeightLow = d;
    }

    public final void setNormalDefaultWeightNormal(double d) {
        this.normalDefaultWeightNormal = d;
    }

    public final void setNormalHighType0WeightHigh(double d) {
        this.normalHighType0WeightHigh = d;
    }

    public final void setNormalHighType0WeightLow(double d) {
        this.normalHighType0WeightLow = d;
    }

    public final void setNormalHighType0WeightNormal(double d) {
        this.normalHighType0WeightNormal = d;
    }

    public final void setNormalHighType1WeightHigh(double d) {
        this.normalHighType1WeightHigh = d;
    }

    public final void setNormalHighType1WeightLow(double d) {
        this.normalHighType1WeightLow = d;
    }

    public final void setNormalHighType1WeightNormal(double d) {
        this.normalHighType1WeightNormal = d;
    }

    public final void setNormalHighWeightHigh(double d) {
        this.normalHighWeightHigh = d;
    }

    public final void setNormalHighWeightLow(double d) {
        this.normalHighWeightLow = d;
    }

    public final void setNormalHighWeightNormal(double d) {
        this.normalHighWeightNormal = d;
    }

    public final void setNormalLowWeightHigh(double d) {
        this.normalLowWeightHigh = d;
    }

    public final void setNormalLowWeightLow(double d) {
        this.normalLowWeightLow = d;
    }

    public final void setNormalLowWeightNormal(double d) {
        this.normalLowWeightNormal = d;
    }

    public final void setWeightHigh(double d) {
        this.weightHigh = d;
    }

    public final void setWeightLow(double d) {
        this.weightLow = d;
    }

    public final void setWeightNormal(double d) {
        this.weightNormal = d;
    }
}
